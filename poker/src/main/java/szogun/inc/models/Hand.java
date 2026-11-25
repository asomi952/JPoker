package szogun.inc.models;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class Hand implements Comparable<Hand>{
    private HandRank handRank;
    private List<Card> handValuableCards;

    public Hand(HandRank handRank, List<Card> handValuableCards) {
        this.handRank = handRank;
        this.handValuableCards = handValuableCards;
    }

    public HandRank getHandRank() {
        return handRank;
    }

    public List<Card> getHandValuableCards() {
        return handValuableCards;
    }

    @Override
    public int compareTo(Hand o) {
        return Integer.compare(this.handRank.getValue(),o.handRank.getValue());
    }

    @Override
    public String toString() {
        return "Hand{" +
                "handRank=" + handRank.name() +
                ", handValuableCards=" + handValuableCards.toString() +
                '}';
    }
}
