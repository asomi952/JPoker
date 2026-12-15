package szogun.inc.logic;

import szogun.inc.models.*;

import java.util.*;
import java.util.stream.Collectors;

public class CardEvaluater {

    public static Hand evaluate(List<Card> cards) {
        Objects.requireNonNull(cards, "Lista kart nie może być null");
        if (cards.size() > 7 || cards.size() < 2) {
            throw new IllegalArgumentException("Ewaluator wymaga od 2 do 7 kart.");
        }
        if (cards.contains(null)) {
            throw new IllegalArgumentException("Lista zawiera puste karty (null)");
        }
        cards.sort(Comparator.comparingInt(Card::getIntValue).reversed());

        List<Card> possibleFlush = allFlush(cards);
        List<Card> possibleStraight = allStraightTwo(cards);
        if(possibleFlush != null && possibleStraight != null){
            Hand possibleStraightFlush = straightFlush(possibleFlush,possibleStraight);
            if(possibleStraightFlush!=null){
                return possibleStraightFlush;
            }
        }
        if (possibleFlush!= null) {
            Hand handFlush = flush(possibleFlush);
            if(handFlush!=null){
                return handFlush;
            }
        }
        if (possibleStraight!=null) {
            Hand handStraight = straight(possibleStraight);
            if(handStraight!=null){
                return handStraight;
            }
        }

        List<List<Card>> possibleDuplicates = allDuplicates(cards);
        return duplicates(possibleDuplicates,cards);
    }

    private static Hand straightFlush(List<Card> possibleFlush, List<Card> possibleStraight){
        Set<CardValue> seekingValue = possibleStraight.stream()
                .map(Card::getValue)
                .collect(Collectors.toSet());

        List<Card> straightDuplicates = possibleStraight.stream()
                .filter(c -> seekingValue.contains(c.getValue()))
                .filter(c -> !possibleStraight.contains(c))
                .collect(Collectors.toList());

        straightDuplicates.addAll(possibleStraight);
        List<Card> possiblePoker = possibleFlush.stream()
                .filter(straightDuplicates::contains)
                .limit(5)
                .collect(Collectors.toList());

        if(possiblePoker.size()==5){
            boolean isSmallPoker = possiblePoker.stream()
                    .allMatch(n->{
                        int value = n.getIntValue();
                        return value <= 5 || value == 14;
                    });
            if(isSmallPoker){
                possiblePoker.sort((Card c1,Card c2)->{
                    if(c1.getIntValue()==14){
                        return 1;
                    }else if(c2.getIntValue()==14){
                        return -1;
                    }else{
                        return Integer.compare(c2.getIntValue(),c1.getIntValue());
                    }
                });
            }
            return returnHand(HandRank.STRAIGHT_FLUSH,possiblePoker);
        }
        return null;
    }


    private static List<Card> allFlush(List<Card> cards) {
        Map<CardColor, List<Card>> newMap = cards.stream()
                .collect(Collectors.groupingBy(Card::getColor));

        for (Map.Entry<CardColor, List<Card>> entry : newMap.entrySet()) {
            if (entry.getValue().size() >= 5) {
                return entry.getValue();
            }
        }
        return null;
    }

    private static Hand flush(List<Card> possibleFlush){
        if(possibleFlush!=null){
            HandRank handFLush = HandRank.FLUSH;
            if(possibleFlush.size()>5){
                List<Card> newFlush = possibleFlush.stream()
                        .limit(5)
                        .collect(Collectors.toList());
                return returnHand(handFLush,newFlush);
            }else if(possibleFlush.size()==5){
                return returnHand(handFLush,possibleFlush);
            }
        }
        return null;
    }


    private static Hand straight(List<Card> possibleStraight){
        HandRank handRank = HandRank.STRAIGHT;
        int straightSize = possibleStraight.size();
        if(straightSize>5){
            List<Card> sureStraight = possibleStraight.stream()
                    .limit(5)
                    .collect(Collectors.toList());
            return returnHand(handRank,sureStraight);
        }else if(straightSize==5){
            return returnHand(handRank,possibleStraight);
        }
        return null;
    }

    private static void addAToStraight(List<Card> possibleStraight, List<Card> cards){
            Set<Integer> onlyValues = possibleStraight.stream()
                    .map(Card::getIntValue)
                    .collect(Collectors.toSet());
            boolean rightStraight = onlyValues.containsAll(Set.of(2, 3, 4, 5));
            if (rightStraight) {
                Card possibleA = cards.stream()
                        .filter(card -> card.getIntValue() == 14)
                        .findAny()
                        .orElse(null);
                if (possibleA != null) {
                    possibleStraight.add(possibleA);
                }
            }
    }

    private static List<List<Card>> allDuplicates(List<Card> cards){

        List<Integer> sortedCardValueList = cards.stream()
                .map(Card::getIntValue).distinct().sorted(Comparator.comparingInt(Integer::intValue).reversed()).toList();
        List<List<Card>> listOfDuplicates = new ArrayList<>();
        for(Integer cardValue: sortedCardValueList){
            List<Card> listOfValue = cards.stream()
                    .filter(card -> card.getIntValue() == cardValue)
                    .collect(Collectors.toList());
            listOfDuplicates.add(listOfValue);
        }

        listOfDuplicates.sort(Comparator.<List<Card>>comparingInt(List::size).reversed());
        return listOfDuplicates;
    }

    private static Hand duplicates(List<List<Card>> possibleDuplicates, List<Card> hand){
        int firstDup;
        int secDup;
        if(possibleDuplicates.size()>=2){
            firstDup = possibleDuplicates.getFirst().size();
            secDup = possibleDuplicates.get(1).size();
        }else if(possibleDuplicates.size()==1){
            firstDup = possibleDuplicates.getFirst().size();
            secDup = 1;
        }else{
            firstDup = 1;
            secDup = 1;
        }


        if(firstDup == 4){
            return returnHand(HandRank.FOUR_KIND,addKickers(possibleDuplicates.getFirst(),hand));
        }else if(firstDup == 3){
            if(secDup >= 2){
                return returnHand(HandRank.FULL_HOUSE,sumToFullHouse(possibleDuplicates));
            }else {
                return returnHand(HandRank.THREE_KIND,addKickers(possibleDuplicates.getFirst(),hand));
            }
        }else if (firstDup == 2) {
            if(secDup == 2){
                return returnHand(HandRank.TWO_PAIR,addKickers(sumOfTwo(possibleDuplicates),hand));
            }else{
                return returnHand(HandRank.PAIR,addKickers(possibleDuplicates.getFirst(),hand));
            }
        }else {
            return returnHand(HandRank.HIGH_CARD,addKickers(hand));
        }
    }

    private static List<Card> addKickers(List<Card> hand, List<Card> allCards){
        int gap = 5 - hand.size();

        if(gap<0){
            return null;
        } else if (gap==0) {
            return allCards.stream()
                    .limit(5)
                    .collect(Collectors.toList());
        } else{
            List<Card> fill = allCards.stream()
                    .filter(n->!hand.contains(n))
                    .limit(gap)
                    .toList();
            List<Card> newHand = new ArrayList<>();
            newHand.addAll(hand);
            newHand.addAll(fill);
            return newHand;
        }
    }

    private static List<Card> addKickers(List<Card> allCards){
        return allCards.stream()
                .limit(5)
                .collect(Collectors.toList());
    }

    private static List<Card> sumOfTwo(List<List<Card>> hand){
        List<Card> sum = new ArrayList<>();
        sum.addAll(hand.getFirst());
        sum.addAll(hand.get(1));
        return sum;
    }

    private static List<Card> sumToFullHouse(List<List<Card>> hand){
        List<Card> sum = new ArrayList<>(hand.getFirst());
        List<Card> secLimited = hand.get(1).stream()
                .limit(2)
                .toList();
        sum.addAll(secLimited);
        return sum;
    }

    private static Hand returnHand(HandRank handRank, List<Card> handCards){
        return new Hand(handRank,handCards);
    }

    private static List<Card> allStraightTwo(List<Card> hand) {
        Set<CardValue> setWithoutDup = hand.stream()
                .map(Card::getValue)
                .collect(Collectors.toSet());
        List<Card> listWithoutDup = hand.stream()
                .filter(n -> {
                    boolean ifContain = setWithoutDup.contains(n.getValue());
                    if (ifContain) {
                        setWithoutDup.remove(n.getValue());
                    }
                    return ifContain;
                }).sorted(Comparator.comparingInt(Card::getIntValue).reversed()).toList();
        List<List<Card>> allStraights = new ArrayList<>();
        List<Card> singleStraight = new ArrayList<>();
        int i=0;
        while(i<listWithoutDup.size()-1){
            singleStraight.add(listWithoutDup.get(i));
            int diff = Math.abs(listWithoutDup.get(i).getIntValue() - listWithoutDup.get((i+1)).getIntValue());
            if(diff != 1){
                List<Card> temp = new ArrayList<>(singleStraight);
                allStraights.add(temp);
                singleStraight.clear();
            }
            i++;
            if(i==listWithoutDup.size()-1){
                if(diff!=1){
                    allStraights.add(List.of(listWithoutDup.get(i)));
                }else{
                    singleStraight.add(listWithoutDup.get(i));
                    List<Card> temp = new ArrayList<>(singleStraight);
                    allStraights.add(temp);
                }
            }
        }
        for(List<Card> singleList : allStraights){
            addAToStraight(singleList,hand);
            if(singleList.size()>=5){
                return singleList;
            }
        }
        return null;
    }


}
