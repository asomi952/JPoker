package szogun.inc.service;

import szogun.inc.models.Card;
import szogun.inc.models.CardColor;
import szogun.inc.models.CardValue;
import szogun.inc.models.Player;

import java.util.ArrayList;
import java.util.List;

public class PokerTable {
    private List<Player> players;
    private List<Card> hand;
    private int stake;

    public PokerTable(List<Player> players) {
        this.players = players;
        this.hand = addHand();
        this.stake = 0;
    }

    public void addPlayer(Player player){
        this.players.add(player);
    }

    private List<Card> addHand(){
        List<Card> newHand = new ArrayList<>();
        for(CardColor color : CardColor.values()){
            for(CardValue value : CardValue.values()){
                newHand.add(new Card(value,color));
            }
        }
        return newHand;
    }

}
