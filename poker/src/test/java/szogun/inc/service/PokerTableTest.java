package szogun.inc.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import szogun.inc.logic.PokerTable;
import szogun.inc.models.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

class PokerTableTest {

    private List<Player> createPlayers(int number, int money, List<String> names){
        List<Player> playerList = new ArrayList<>();
        for(int i=0; i<number; i++){
            playerList.add(new Player(names.get(i), money));
        }
        return playerList;
    }

    private Card createCard(int value, String color){

        CardValue cardValue = Arrays.stream(CardValue.values())
                .filter(e -> {
                    int number = e.getRank();
                    return number==value;
                })
                .findFirst().get();
        CardColor cardColor = Arrays.stream(CardColor.values())
                .filter(e -> {
                    String trimColor = color.trim();
                    String trimCardColor = e.toString().trim();
                    return trimColor.equalsIgnoreCase(trimCardColor);
                })
                .findFirst().get();
        return new Card(cardValue,cardColor);
    }



    private List<Card> createListOfCards(String cards){
        String[] cardArray = cards.split(",");
        List<String> cardInputs = Arrays.stream(cardArray).toList();
        List<Card> newList = new ArrayList<>();
        for(int i=0; i<cardInputs.size(); i+=2){
            int value = Integer.parseInt(cardInputs.get(i));
            String color = cardInputs.get(i+1);
            newList.add(createCard(value,color));
        }
        return newList;
    }

    @Test
    void preflopDeal(){
        List<Player> playerList= createPlayers(3,2000, List.of("1","2","3"));
        PokerTable pokerTable = new PokerTable(playerList,200,100,0);
        pokerTable.init();
        List<Player> playerList1 = pokerTable.getPlayers();
        assertEquals(2000, playerList1.get(0).getMoney());
        assertEquals(1900, playerList1.get(1).getMoney());
        assertEquals(1800, playerList1.get(2).getMoney());
        assertEquals(0, pokerTable.getIndexOfCurrentPlayer());
        assertEquals(0,pokerTable.getIndexOfDealer());
        assertEquals(Phase.PREFLOP, pokerTable.getCurrentPhase());
        assertEquals(300,pokerTable.getStake());
        assertEquals(200,pokerTable.getCurrentBet());
        for(Player p : playerList1){
            assertEquals(2,p.getHand().size());
        }
    }

    @Test
    void preflopIllegalStatements(){
        List<Player> playerList= createPlayers(3,2000, List.of("1","2","3"));
        PokerTable pokerTable = new PokerTable(playerList,200,100,0);
        pokerTable.init();
        Player player1 = playerList.get(0);
        Player player2 = playerList.get(1);
        assertThrows(NumberFormatException.class, () -> pokerTable.bet(player2,200,ActionType.RAISE));
        assertThrows(IllegalArgumentException.class, () -> pokerTable.bet(player1,50,ActionType.CHECK));
        assertEquals(2000, playerList.get(0).getMoney());
        assertEquals(1900, playerList.get(1).getMoney());
        assertEquals(1800, playerList.get(2).getMoney());
        assertEquals(0, pokerTable.getIndexOfCurrentPlayer());
        assertEquals(0, pokerTable.getIndexOfDealer());
        assertEquals(Phase.PREFLOP, pokerTable.getCurrentPhase());
        assertEquals(300,pokerTable.getStake());
        assertEquals(200,pokerTable.getCurrentBet());
        for(Player p : playerList){
            assertEquals(2,p.getHand().size());
        }
    }

    @Test
    void preflopFirstTwoFold(){
        List<Player> playerList= createPlayers(3,2000, List.of("1","2","3"));
        PokerTable pokerTable = new PokerTable(playerList,200,100,0);
        pokerTable.init();
        pokerTable.bet(playerList.get(0),0,ActionType.FOLD);
        pokerTable.bet(playerList.get(1),0,ActionType.FOLD);
        assertEquals(List.of(playerList.get(2)),pokerTable.getWinner());
        assertEquals(2100,playerList.get(2).getMoney());
        assertEquals(Phase.SHOWDOWN,pokerTable.getCurrentPhase());
        for(Player p : playerList){
            assertEquals(2,p.getHand().size());
        }
    }

    @Test
    void flopDeal(){
        List<Player> playerList= createPlayers(3,2000, List.of("1","2","3"));
        PokerTable pokerTable = new PokerTable(playerList,200,100,0);
        pokerTable.init();
        assertEquals(300,pokerTable.getStake());
        assertEquals(200,pokerTable.getCurrentBet());
        pokerTable.bet(playerList.get(0),0,ActionType.CALL);
        assertEquals(500,pokerTable.getStake());
        assertEquals(200,pokerTable.getCurrentBet());
        assertEquals(200,playerList.get(0).getBet());
        pokerTable.bet(playerList.get(1),0,ActionType.CALL);
        assertEquals(600,pokerTable.getStake());
        assertEquals(200,pokerTable.getCurrentBet());
        assertEquals(200,playerList.get(1).getBet());
        pokerTable.bet(playerList.get(2),0,ActionType.CHECK);
        assertEquals(600,pokerTable.getStake());
        assertEquals(0,pokerTable.getCurrentBet());
        assertEquals(0,playerList.get(2).getBet());
        assertEquals(Phase.FLOP,pokerTable.getCurrentPhase());
        assertEquals(3,pokerTable.getCommunityCards().size());

    }

    @Test
    void raiseFlopDeal(){
        List<Player> playerList= createPlayers(3,2000, List.of("1","2","3"));
        PokerTable pokerTable = new PokerTable(playerList,200,100,0);
        pokerTable.init();
        pokerTable.bet(playerList.get(0),0,ActionType.CALL);
        pokerTable.bet(playerList.get(1),0,ActionType.CALL);
        pokerTable.bet(playerList.get(2),0,ActionType.CHECK);
        assertEquals(Phase.FLOP,pokerTable.getCurrentPhase());
        assertEquals(0,pokerTable.getIndexOfDealer());
        assertEquals(1,pokerTable.getIndexOfCurrentPlayer());
        pokerTable.bet(playerList.get(1),0,ActionType.CHECK);
        pokerTable.bet(playerList.get(2),0,ActionType.CHECK);
        pokerTable.bet(playerList.get(0),100,ActionType.RAISE);
        assertEquals(1,pokerTable.getIndexOfCurrentPlayer());
        assertEquals(Phase.FLOP,pokerTable.getCurrentPhase());
        assertEquals(100,pokerTable.getCurrentBet());
        assertEquals(700,pokerTable.getStake());
        pokerTable.bet(playerList.get(1),0,ActionType.CALL);
        pokerTable.bet(playerList.get(2),0,ActionType.CALL);
        assertEquals(Phase.TURN,pokerTable.getCurrentPhase());
        assertEquals(4,pokerTable.getCommunityCards().size());
    }

    @Test
    void riverShowdown(){
        List<Player> playerList= createPlayers(2,2000, List.of("1","2"));
        String string = "14,spades,13,clubs,14,hearts,13,diamonds,2,spades,5,hearts,9,clubs,7,diamonds,11,spades";
        List<Card> cardList = createListOfCards(string);
        List<Card> firstHand = new ArrayList<>();
        firstHand.add(cardList.get(0));
        firstHand.add(cardList.get(2));
        List<Card> secondHand = new ArrayList<>();
        secondHand.add(cardList.get(1));
        secondHand.add(cardList.get(3));
        List<Card> communityCards = cardList.stream()
                .filter(n->{
                    return !firstHand.contains(n) && !secondHand.contains(n);
                }).toList();
        Deck deck = new Deck(cardList);
        PokerTable pokerTable = new PokerTable(playerList,200,100,0,deck);

        pokerTable.init();

        assertEquals(firstHand,playerList.get(0).getHand());
        assertEquals(secondHand,playerList.get(1).getHand());

        pokerTable.bet(playerList.get(0),0,ActionType.CALL);
        pokerTable.bet(playerList.get(1),0,ActionType.CHECK);

        assertEquals(Phase.FLOP,pokerTable.getCurrentPhase());
        assertEquals(400,pokerTable.getStake());
        assertEquals(3,pokerTable.getCommunityCards().size());

        pokerTable.bet(playerList.get(1),200,ActionType.RAISE);
        pokerTable.bet(playerList.get(0),0,ActionType.CALL);

        assertEquals(Phase.TURN,pokerTable.getCurrentPhase());
        assertEquals(4,pokerTable.getCommunityCards().size());
        assertEquals(800,pokerTable.getStake());

        pokerTable.bet(playerList.get(1),0,ActionType.CHECK);
        pokerTable.bet(playerList.get(0),0,ActionType.CHECK);

        assertEquals(Phase.RIVER,pokerTable.getCurrentPhase());
        assertEquals(800,pokerTable.getStake());
        assertEquals(communityCards,pokerTable.getCommunityCards());

        pokerTable.bet(playerList.get(1),0,ActionType.CHECK);

        assertEquals(800,pokerTable.getStake());

        pokerTable.bet(playerList.get(0),200,ActionType.RAISE);
        pokerTable.bet(playerList.get(1),0,ActionType.CALL);

        assertEquals(1200,pokerTable.getStake());
        assertEquals(Phase.SHOWDOWN,pokerTable.getCurrentPhase());
        assertEquals(List.of(playerList.get(0)),pokerTable.getWinner());
        assertEquals(2600,pokerTable.getWinner().getFirst().getMoney());
        assertEquals(1400,pokerTable.getPlayers().get(1).getMoney());
    }

    @Test
    void showdownSplit(){
        List<Player> playerList= createPlayers(2,2000, List.of("1","2"));
        String string = "2,clubs,4,hearts,3,diamonds,5,spades,10,spades,11,hearts,12,clubs,13,diamonds,14,spades";
        List<Card> cardList = createListOfCards(string);
        List<Card> firstHand = new ArrayList<>();
        firstHand.add(cardList.get(0));
        firstHand.add(cardList.get(2));
        List<Card> secondHand = new ArrayList<>();
        secondHand.add(cardList.get(1));
        secondHand.add(cardList.get(3));
        List<Card> communityCards = cardList.stream()
                .filter(n->{
                    return !firstHand.contains(n) && !secondHand.contains(n);
                }).toList();
        Deck deck = new Deck(cardList);
        PokerTable pokerTable = new PokerTable(playerList,200,100,0,deck);

        pokerTable.init();

        assertEquals(firstHand,playerList.get(0).getHand());
        assertEquals(secondHand,playerList.get(1).getHand());

        pokerTable.bet(playerList.get(0),0,ActionType.CALL);
        pokerTable.bet(playerList.get(1),0,ActionType.CHECK);

        assertEquals(Phase.FLOP,pokerTable.getCurrentPhase());
        assertEquals(400,pokerTable.getStake());
        assertEquals(3,pokerTable.getCommunityCards().size());

        pokerTable.bet(playerList.get(1),200,ActionType.RAISE);
        pokerTable.bet(playerList.get(0),0,ActionType.CALL);

        assertEquals(Phase.TURN,pokerTable.getCurrentPhase());
        assertEquals(4,pokerTable.getCommunityCards().size());
        assertEquals(800,pokerTable.getStake());

        pokerTable.bet(playerList.get(1),0,ActionType.CHECK);
        pokerTable.bet(playerList.get(0),0,ActionType.CHECK);

        assertEquals(Phase.RIVER,pokerTable.getCurrentPhase());
        assertEquals(800,pokerTable.getStake());
        assertEquals(communityCards,pokerTable.getCommunityCards());

        pokerTable.bet(playerList.get(1),0,ActionType.CHECK);

        assertEquals(800,pokerTable.getStake());

        pokerTable.bet(playerList.get(0),200,ActionType.RAISE);
        pokerTable.bet(playerList.get(1),0,ActionType.CALL);

        assertEquals(1200,pokerTable.getStake());
        assertEquals(Phase.SHOWDOWN,pokerTable.getCurrentPhase());
        assertEquals(playerList,pokerTable.getWinner());
        assertEquals(2000,pokerTable.getWinner().getFirst().getMoney());
        assertEquals(2000,pokerTable.getPlayers().get(1).getMoney());

    }


}
