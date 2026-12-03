package szogun.inc.models;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private final ArrayList<Card> cardDeck;

    public Deck() {
        this.cardDeck = new ArrayList<>();
        setup();
    }

    private void setup(){
        for(CardColor cardColor : CardColor.values()){
            for(CardValue cardValue : CardValue.values()){
                cardDeck.add(new Card(cardValue,cardColor));
            }
        }
        shuffle();
    }

    private void shuffle(){
        Collections.shuffle(cardDeck);
    }

    public Card getFirstCard(){
        Card topCard = cardDeck.getFirst();
        cardDeck.remove(topCard);
        return topCard;
    }
}
