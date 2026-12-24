package szogun.inc.models;

import szogun.inc.logic.CardEvaluater;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

public class Player {
    private int id;
    private String name;
    private int money;
    private ActionType action;
    private Hand ranking;
    private List<Card> hand = new ArrayList<>();
    private int givenStake;
    private int Bet;

    public Player(String name, int money) {
        this.id = name.hashCode();
        this.name = name;
        this.money = money;
        givenStake = 0;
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

    public Hand getRanking() {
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

    public void addMoney(int money){
        this.money += money;
    }

    public void deductMoney(int cost){
        money -= cost;
    }

    public void setAction(ActionType action) {
        this.action = action;
    }

    public void setRanking(Hand ranking) {
        this.ranking = ranking;
    }

    public void addCard(Card card){
        hand.add(card);
    }

    public int getBet() {
        return Bet;
    }

    public void setBet(int bet) {
        this.Bet = bet;
    }

    public void addBet(int bet){
        this.Bet += bet;
    }

    public void evaluateCards(List<Card> communityCards){
        List<Card> allCards = new ArrayList<>();
        allCards.addAll(communityCards);
        allCards.addAll(hand);
        ranking = CardEvaluater.evaluate(allCards);
    }

    public int getGivenStake() {
        return givenStake;
    }

    public int getId() {
        return id;
    }
}
