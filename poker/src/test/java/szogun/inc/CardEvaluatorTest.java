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
        List<Hand> handList = assertionQuery(cards, HandRank.FULL_HOUSE);

        assertEquals(handList.get(0), handList.get(1));
    }

    @Test
    void shouldReturnTwoPairsWhenThreePairsOccurs(){
        String cards = "14,hearts,14,diamonds,13,clubs,13,hearts,5,spades,5,diamonds,2,clubs";
        List<Hand> handList = assertionQuery(cards, HandRank.TWO_PAIR);

        assertEquals(handList.get(0), handList.get(1));
    }

    @Test
     void shouldReturnFlushWhenStraightOccurs(){
        String cards = "14,hearts,13,hearts,5,hearts,4,hearts,2,hearts,6,spades,3,clubs";
        List<Hand> handList = assertionQuery(cards, HandRank.FLUSH);

        assertEquals(handList.get(0), handList.get(1));
    }

    @Test
     void shouldReturnLowStraightWhenOccurs(){
        String cards = "5,spades,4,hearts,3,diamonds,2,clubs,14,spades,13,hearts,9,diamonds";
        List<Hand> handList = assertionQuery(cards,HandRank.STRAIGHT);

        assertEquals(handList.get(0),handList.get(1));
    }

    @Test
     void shouldReturnStraightWhenPairOccurs(){
        String cards = "10,spades,9,hearts,8,diamonds,7,clubs,6,spades,9,diamonds,2,hearts";
        List<Hand> handList = assertionQuery(cards,HandRank.STRAIGHT);

        assertEquals(handList.get(0),handList.get(1));
    }

    @Test
     void shouldReturnFlushWhenOneColorOccurs(){
        String cards = "14,spades,13,spades,11,spades,9,spades,7,spades,4,spades,2,spades";
        List<Hand> handList = assertionQuery(cards,HandRank.FLUSH);

        assertEquals(handList.get(0),handList.get(1));
    }

    @Test
     void shouldReturnFourOfAKindWhenOccurs(){
        String cards = "8,spades,8,hearts,8,diamonds,8,clubs,13,spades,12,hearts,2,diamonds";
        List<Hand> handList = assertionQuery(cards, HandRank.FOUR_KIND);

        assertEquals(handList.get(0), handList.get(1));
    }

    @Test
     void shouldReturnStraightFlushWhenOccurs(){
        String cards = "9,hearts,8,hearts,7,hearts,6,hearts,5,hearts,14,hearts,13,hearts";
        List<Hand> handList = assertionQuery(cards, HandRank.STRAIGHT_FLUSH);

        assertEquals(handList.get(0),handList.get(1));
    }

    @Test
     void shouldReturnPairWhenSixCardsOccurs(){
        String cards = "12,spades,12,hearts,14,diamonds,11,clubs,9,spades,4,hearts";
        List<Hand> handList = assertionQuery(cards, HandRank.PAIR);

        assertEquals(handList.get(0),handList.get(1));
    }

    @Test
     void shouldReturnHighCardWhenTwoCardsOccurs(){
        String cards = "14,spades,13,hearts";
        List<Hand> handList = assertionQuery(cards, HandRank.HIGH_CARD);

        assertEquals(handList.get(0),handList.get(1));
    }
}
