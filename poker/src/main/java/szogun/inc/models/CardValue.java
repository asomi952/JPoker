package szogun.inc.models;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Stream;

public enum CardValue {
    TWO(2,"2"),
    THREE(3,"3"),
    FOUR(4,"4"),
    FIVE(5,"5"),
    SIX(6,"6"),
    SEVEN(7,"7"),
    EIGHT(8,"8"),
    NINE(9,"9"),
    TEN(10,"10"),
    JACK(11,"J"),
    QUEEN(12,"Q"),
    KING(13,"K"),
    ACE(14,"A");

    private final int rank;
    private final String symbol;

    CardValue(int rank, String symbol) {
        this.rank = rank;
        this.symbol = symbol;
    }

    public int getRank() {
        return rank;
    }

    public String getSymbol() {
        return symbol;
    }

}
