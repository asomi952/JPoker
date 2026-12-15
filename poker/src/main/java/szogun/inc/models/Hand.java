package szogun.inc.models;

import java.util.*;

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
        int sameRank = Integer.compare(this.handRank.getValue(),o.handRank.getValue());
        if(sameRank == 0){
            if(this.handValuableCards.equals(o.handValuableCards)){
                return 0;
            }else{
                for(int i=0; i<this.handValuableCards.size()||i<o.handValuableCards.size();i++){
                    int diff = this.handValuableCards.get(i).compareTo(o.handValuableCards.get(i));
                    if(diff != 0){
                        return diff;
                    }
                }
            }
        }

        return sameRank;
    }

    @Override
    public boolean equals(Object obj) {
        if(obj == this){
            return true;
        }

        if(!(obj instanceof Hand)){
            return false;
        }
        return this.handRank.equals(((Hand) obj).getHandRank()) && this.handValuableCards.equals(((Hand) obj).getHandValuableCards());
    }

    @Override
    public String toString() {
        return "Hand{" +
                "handRank=" + handRank.name() +
                ", handValuableCards=" + handValuableCards.toString() +
                '}';
    }
}
