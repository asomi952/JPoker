package szogun.inc.models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Deck {
    private final List<Card> cardDeck;

    public Deck() {
        this.cardDeck = new ArrayList<>();
        setup();
    }

    public Deck(List<Card> cardList){
        this.cardDeck = cardList;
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
