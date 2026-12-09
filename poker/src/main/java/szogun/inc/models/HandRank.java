package szogun.inc.models;

import java.util.ArrayList;
import java.util.Comparator;

public enum HandRank{
    STRAIGHT_FLUSH(9,"Straight flush"),
    FOUR_KIND(8,"Four of a kind"),
    FULL_HOUSE(7,"Full house"),
    FLUSH(6,"Flush"),
    STRAIGHT(5,"Straight"),
    THREE_KIND(4,"Three of a kind"),
    TWO_PAIR(3,"Two pairs"),
    PAIR(2,"Pair"),
    HIGH_CARD(1,"High card");
    private final int value;
    private final String name;

    HandRank(int value, String name) {
        this.value = value;
        this.name = name;
    }

    public int getValue() {
        return value;
    }

    public String getName() {
        return name;
    }



}
