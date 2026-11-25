package szogun.inc.models;

import java.util.stream.Stream;

public enum CardColor {
    HEARTS,
    DIAMONDS,
    CLUBS,
    SPADES;

    public static Stream<CardColor> stream(){
        return Stream.of(CardColor.values());
    }

}

