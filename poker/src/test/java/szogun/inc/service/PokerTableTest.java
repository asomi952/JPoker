package szogun.inc.service;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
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
        assertEquals(playerList.get(2),pokerTable.getWinner());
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

}