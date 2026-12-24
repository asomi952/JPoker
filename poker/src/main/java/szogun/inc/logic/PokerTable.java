package szogun.inc.logic;

import szogun.inc.models.*;

import java.util.*;

public class PokerTable {
    private int id;
    private List<Player> players;
    private Deck cardDeck;
    private int stake;
    private int currentBet;
    private int indexOfDealer;
    private int indexOfCurrentPlayer;
    private final int bigBlind;
    private final int smallBlind;
    private List<Card> communityCards = new ArrayList<>();
    private Phase currentPhase;
    private List<Player> winners = new ArrayList<>();

    public PokerTable(List<Player> players, int bigBlind, int smallBlind, int indexOfDealer) {
        this.id = players.hashCode();
        this.players = players;
        this.cardDeck = new Deck();
        this.stake = 0;
        this.bigBlind = bigBlind;
        this.currentBet = bigBlind;
        this.smallBlind = smallBlind;
        this.indexOfDealer = indexOfDealer;
    }

    public PokerTable(List<Player> players, int bigBlind, int smallBlind, int indexOfDealer, Deck cardDeck) {
        this.players = players;
        this.cardDeck = cardDeck;
        this.currentBet = bigBlind;
        this.stake = 0;
        this.bigBlind = bigBlind;
        this.smallBlind = smallBlind;
        this.indexOfDealer = indexOfDealer;
    }

    public void addPlayer(Player player){
        this.players.add(player);
    }
    public void removePlayer(Player player){
        this.players.remove(player);
    }

    public synchronized void init(){
        for(Player p : players){
            p.setAction(null);
        }
        currentPhase = Phase.PREFLOP;
        phaseResults();
    }

    public synchronized void bet(Player player, int bet, ActionType actionType){
        if(bet<0){
            throw new NumberFormatException("Nie można wybrać ujemnej ilości pieniędzy");
        }
        if(!players.contains(player)){
            throw new NumberFormatException("Gracz " + player.getName() + " nie należy do rozgrywki");
        }
        int indexOfPlayer = players.indexOf(player);
        if(indexOfPlayer != indexOfCurrentPlayer){
            throw new NumberFormatException("Tura gracza " + player.getName() + " jeszcze się nie zaczęła");
        }
        if(player.getAction() == ActionType.ALL_IN || player.getAction() == ActionType.FOLD){
            throw new RuntimeException("Nie można wykonać akcji, spasowałeś lub dałeś all in");
        }
        chooseActionType(actionType,bet,player);
        indexOfCurrentPlayer = (indexOfCurrentPlayer+1)%players.size();
        checkPhase();
    }

    public synchronized void checkPhase(){
        boolean turnIsOver = true;
        int numberOfPlayersLeft = Math.toIntExact(players.stream()
                .filter(p -> {
                    return p.getAction() != ActionType.FOLD;
                })
                .count());
        if(numberOfPlayersLeft == 1){
            currentPhase = Phase.SHOWDOWN;
            phaseResults();
        }else {
            for (Player p : players) {
                if (p.getAction() == ActionType.FOLD || p.getAction() == ActionType.ALL_IN) {
                    continue;
                } else {
                    if (turnIsOver && (p.getBet() != currentBet || p.getAction()==null)) turnIsOver = false;
                }
            }
            if (turnIsOver) {
                if (currentPhase != Phase.SHOWDOWN) {
                    currentPhase = Phase.values()[(currentPhase.ordinal() + 1) % Phase.values().length];
                }
                phaseResults();
            }
        }
    }

    private void phaseResults(){
        switch (currentPhase){
            case PREFLOP -> {
                for(int i=0; i<2; i++){
                    for(Player p : players){
                        p.addCard(cardDeck.getFirstCard());
                    }
                }
                setBlinds();
                setEvaluation();
            }

            case FLOP -> {
                for(int i=0; i<3; i++){
                    communityCards.add(cardDeck.getFirstCard());
                }
                setNewPhase();
            }

            case TURN, RIVER -> {
                communityCards.add(cardDeck.getFirstCard());
                setNewPhase();
            }

            case SHOWDOWN -> {
                findWinner();
            }

        }
    }

    private void chooseActionType(ActionType actionType, int bet, Player player){
        switch (actionType){
            case CHECK -> {
                if(player.getBet() != currentBet){
                    throw new IllegalArgumentException("Nie możesz sprawdzić bez wyrównania zakładu");
                }
                player.setAction(ActionType.CHECK);
            }

            case CALL -> {
                int diff = currentBet - player.getBet();
                if (diff <= 0 || player.getMoney() < diff){
                    throw new IllegalArgumentException("Nie możesz wyrównać, nie posiadasz takiej ilości pieniędzy lub masz już wyrównane");
                }
                pay(diff,players.indexOf(player), ActionType.CALL);
            }

            case RAISE -> {
                int diff = currentBet - player.getBet();
                if(bet<=diff || player.getMoney()<=bet){
                    throw new IllegalArgumentException("Nie możesz podbić, za mała stawka lub nie posiadasz takiej ilości pieniędzy");
                }
                currentBet = bet;
                pay(bet,players.indexOf(player), ActionType.RAISE);
            }

            case FOLD -> {
                player.setAction(ActionType.FOLD);
            }

            case ALL_IN -> {
                if (player.getMoney()<0){
                    throw new IllegalArgumentException("Niepoprawna ilość pieniędzy");
                }
                int all = player.getMoney();
                if(currentBet<all){
                    currentBet = all;
                }
                pay(player.getMoney(),players.indexOf(player),ActionType.ALL_IN);
            }
        }
    }

    public synchronized void setBlinds(){
        if(players.size()>=3){
            int smallBlindIndex = (indexOfDealer + 1)%players.size();
            payBlind(smallBlind, smallBlindIndex);
            int bigBlindIndex = (smallBlindIndex+1)%players.size();
            payBlind(bigBlind, bigBlindIndex);
            indexOfCurrentPlayer = (bigBlindIndex+1)%players.size();
        }else if(players.size()==2){
            int smallBlindIndex = indexOfDealer;
            payBlind(smallBlind, smallBlindIndex);
            int bigBlindIndex = (smallBlindIndex+1)%players.size();
            payBlind(bigBlind, bigBlindIndex);
            indexOfCurrentPlayer = (bigBlindIndex+1)%players.size();
        } else{
            throw new NumberFormatException("Liczba graczy musi być większa niż 2");
        }


    }

    private void payBlind(int blind, int index){
        Player blindPlayer = players.get(index);
        if(blindPlayer.getMoney()>=blind){
            blindPlayer.deductMoney(blind);
            stake += blind;
            blindPlayer.addBet(blind);
        }else{
            int money = blindPlayer.getMoney();
            stake += money;
            blindPlayer.setAction(ActionType.ALL_IN);
            blindPlayer.setMoney(0);
        }
    }

    private void pay(int bet, int index, ActionType actionType){
        Player player = players.get(index);
        if(bet+player.getBet() < currentBet && (actionType!=ActionType.ALL_IN)){
            throw new RuntimeException("Nie możesz postawić mniej niż obecny zakład");
        }
        if(player.getMoney()>bet){
            stake +=bet;
            player.deductMoney(bet);
            player.addBet(bet);
            player.setAction(actionType);
        }
    }

    private void setEvaluation(){
        for(Player p : players){
            p.evaluateCards(communityCards);
        }
    }

    private void findWinner(){
        List<Player> showdownPlayers = players.stream()
                .filter(p -> {
                    return (p.getAction() != ActionType.FOLD);
                })
                .sorted(Comparator.comparing(Player::getRanking).reversed())
                .toList();
        winners = showdownPlayers.stream()
                        .filter(p->{
                            return showdownPlayers.getFirst().getRanking().equals(p.getRanking());
                        })
                                .toList();
        for(Player p : winners){
            p.addMoney(stake/winners.size());
        }
    }

    private void setNewPhase(){
        indexOfCurrentPlayer = (indexOfDealer+1)%players.size();
        for(Player p : players){
            if(p.getAction()!=ActionType.FOLD || p.getAction()!=ActionType.ALL_IN){
                p.setAction(null);
                p.setBet(0);
            }
            p.evaluateCards(communityCards);
        }
        currentBet = 0;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Deck getCardDeck() {
        return cardDeck;
    }

    public int getStake() {
        return stake;
    }

    public int getCurrentBet() {
        return currentBet;
    }

    public int getIndexOfDealer() {
        return indexOfDealer;
    }

    public int getIndexOfCurrentPlayer() {
        return indexOfCurrentPlayer;
    }

    public int getBigBlind() {
        return bigBlind;
    }

    public int getSmallBlind() {
        return smallBlind;
    }

    public List<Card> getCommunityCards() {
        return communityCards;
    }

    public Phase getCurrentPhase() {
        return currentPhase;
    }

    public List<Player> getWinner() {
        return winners;
    }

    public int getId() {
        return id;
    }
}
