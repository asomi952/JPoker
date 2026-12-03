package szogun.inc.models;

import java.util.ArrayList;
import java.util.List;

public class Player {
    private String name;
    private int money;
    private ActionType action;
    private HandRank ranking;
    private List<Card> hand = new ArrayList<>();

    public Player(String name, int money) {
        this.name = name;
        this.money = money;
    }

    public String getName() {
        return name;
    }

    public int getMoney() {
        return money;
    }

    public ActionType getAction() {
        return action;
    }

    public HandRank getRanking() {
        return ranking;
    }

    public List<Card> getHand() {
        return hand;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setMoney(int money) {
        this.money = money;
    }

    public void deductMoney(int cost){
        money -= cost;
    }

    public void setAction(ActionType action) {
        this.action = action;
    }

    public void setRanking(HandRank ranking) {
        this.ranking = ranking;
    }

    public void addCard(Card card){
        hand.add(card);
    }
}
