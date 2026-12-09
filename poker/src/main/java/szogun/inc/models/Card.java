package szogun.inc.models;

import java.util.Objects;

public class Card implements Comparable<Card>{
    private final CardValue value;
    private final CardColor color;

    public Card(CardValue value, CardColor color) {
        this.value = value;
        this.color = color;
    }

    public CardColor getColor() {
        return color;
    }

    public CardValue getValue() {
        return this.value;
    }

    public int getIntValue(){
        return this.value.getRank();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return value == card.value;
    }

    @Override
    public int hashCode() {
        return Objects.hash(value, color);
    }

    @Override
    public String toString() {
        return "Card{" +
                "value=" + value +
                ", color=" + color +
                '}';
    }

    @Override
    public int compareTo(Card o) {
        return Integer.compare(this.getIntValue(),o.getIntValue());
    }
}
