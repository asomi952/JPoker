package szogun.inc.models;

import java.util.Objects;

public class Card {
    private CardValue value;
    private CardColor color;

    public Card(CardValue value, CardColor color) {
        this.value = value;
        this.color = color;
    }

    public boolean isSameColour(Card otherCard){
        return (this.color == otherCard.color);
    }

    public boolean isSameValue(Card otherCard){
        return (this.value == otherCard.value);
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
        return value == card.value && color == card.color;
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
}
