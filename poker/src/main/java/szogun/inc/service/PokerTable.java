package szogun.inc.service;

import szogun.inc.models.*;

import java.util.ArrayList;
import java.util.List;

public class PokerTable {
    private List<Player> players;
    private Deck cardDeck;
    private int stake;
    private int currentBet;
    private Player dealer;
    private int bigBlind;
    private int smallBlind;

    public PokerTable(List<Player> players, int bigBlind, int smallBlind) {
        this.players = players;
        this.cardDeck = new Deck();
        this.stake = 0;
        this.bigBlind = bigBlind;
        this.smallBlind = smallBlind;
    }

    public void addPlayer(Player player){
        this.players.add(player);
    }
    public void removePlayer(Player player){
        this.players.remove(player);
    }

    private void preflop(){
        dealer = players.getFirst();
        for(int i=0; i<2; i++){
            for(Player listOfPlayers : players){
                listOfPlayers.addCard(cardDeck.getFirstCard());
            }
        }
        currentBet = bigBlind;
    }

    private void betting(List<Player> listOfPlayers){

        for(Player players : listOfPlayers){

        }
    }

    private void setBlind(Player player, int blind){
        if(player.getMoney()>=blind){
            stake += blind;
            player.deductMoney(blind);
        }else{
            stake += player.getMoney();
            player.setAction(ActionType.ALL_IN);
            player.setMoney(0);
        }
    }

}
