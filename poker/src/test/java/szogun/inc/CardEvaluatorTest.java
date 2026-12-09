package szogun.inc;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import szogun.inc.logic.CardEvaluater;
import szogun.inc.models.*;

import java.util.*;
import java.util.stream.Collectors;

import static org.junit.jupiter.api.Assertions.*;
 class CardEvaluatorTest {

    private Card createCard(int value, String color){

            CardValue cardValue = Arrays.stream(CardValue.values())
                    .filter(e -> {
                        int number = e.getRank();
                        return number==value;
                    })
                    .findFirst().get();
            CardColor cardColor = Arrays.stream(CardColor.values())
                    .filter(e -> {
                        String trimColor = color.trim();
                        String trimCardColor = e.toString().trim();
                        return trimColor.equalsIgnoreCase(trimCardColor);
                    })
                    .findFirst().get();
        return new Card(cardValue,cardColor);
    }



    private List<Card> createListOfCards(String cards){
        String[] cardArray = cards.split(",");
        List<String> cardInputs = Arrays.stream(cardArray).toList();
        List<Card> newList = new ArrayList<>();
        for(int i=0; i<cardInputs.size(); i+=2){
            int value = Integer.parseInt(cardInputs.get(i));
            String color = cardInputs.get(i+1);
            newList.add(createCard(value,color));
        }
        return newList;
    }

     private List<Hand> assertionQuery(String cards, HandRank handRank){
        List<Hand> handList = new ArrayList<>();
        List<Card> cardsForCheck = createListOfCards(cards);
        List<Card> handCards;
        if(cardsForCheck.size()>5){
            handCards = cardsForCheck.stream()
                    .limit(5)
                    .collect(Collectors.toList());
        }else{
            handCards = new ArrayList<>(cardsForCheck);
        }
        Collections.shuffle(cardsForCheck);
        Hand hand = new Hand(handRank,handCards);
        handList.add(hand);
        handList.add(CardEvaluater.evaluate(cardsForCheck));
        return handList;
     }

    @Test
    void shouldReturnFullHouseWhenTwoThreesOccurs() {
        String cards = "14,hearts,14,diamonds,14,clubs,13,hearts,13,spades,13,diamonds,2,clubs";
        String handCards = "14,hearts,14,diamonds,14,clubs,13,hearts,13,spades";
        List<Card> handForShuffle = createListOfCards(cards);
        List<Card> handForRank = createListOfCards(handCards);
        Hand fullHouse = new Hand(HandRank.FULL_HOUSE,handForRank);
        Collections.shuffle(handForShuffle);

        assertEquals(fullHouse, CardEvaluater.evaluate(handForShuffle));
    }

    @Test
    void shouldReturnTwoPairsWhenThreePairsOccurs(){
        String cards = "14,hearts,14,diamonds,13,clubs,13,hearts,5,spades,5,diamonds,2,clubs";
        String handCards = "14,hearts,14,diamonds,13,clubs,13,hearts,5,spades";
        List<Card> handForShuffle = createListOfCards(cards);
        List<Card> handForRank = createListOfCards(handCards);
        Hand fullhouse = new Hand(HandRank.FULL_HOUSE,handForRank);
        Collections.shuffle(handForShuffle);

        assertEquals(fullhouse,CardEvaluater.evaluate(handForShuffle));
    }

    @Test
     void shouldReturnColorWhenStraightOccurs(){
        String cards = "14,hearts,13,hearts,9,hearts,5,hearts,2,hearts,6,spades,4,clubs,3,diamonds";
        String handCards = "14,hearts,13,hearts,9,hearts,5,hearts,2,hearts";
        List<Card> handForShuffle = createListOfCards(cards);
        List<Card> handForRank = createListOfCards(handCards);
        Hand hand = new Hand(HandRank.FLUSH,handForRank);
        Collections.shuffle(handForShuffle);

        assertEquals(hand,CardEvaluater.evaluate(handForShuffle));
    }

    @Test
     void shouldReturnLowStraightWhenOccurs(){
        String cards = "6,clubs,5,spades,4,diamonds,3,hearts,2,clubs,14,diamonds,13,spades,9,clubs";
        List<Hand> handList = assertionQuery(cards,HandRank.STRAIGHT);

        assertEquals(handList.get(0),handList.get(1));
    }

    @Test
     void shoudlReturnStraightWhen

}
