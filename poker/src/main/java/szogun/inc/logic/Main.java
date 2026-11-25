package szogun.inc.logic;

import szogun.inc.models.Card;
import szogun.inc.models.CardColor;
import szogun.inc.models.CardValue;
import szogun.inc.models.Hand;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {


        List<Card> test1 = new ArrayList<>(List.of(
                new Card(CardValue.ACE, CardColor.SPADES), new Card(CardValue.KING, CardColor.SPADES),
                new Card(CardValue.QUEEN, CardColor.SPADES), new Card(CardValue.JACK, CardColor.SPADES),
                new Card(CardValue.TEN, CardColor.SPADES), new Card(CardValue.TWO, CardColor.HEARTS),
                new Card(CardValue.THREE, CardColor.CLUBS)
        ));

        // 2. Baby Straight Flush (Poker A-5 - o tym rozmawialiśmy, najtrudniejszy test)
        // Oczekiwane 5 kart: 5♥, 4♥, 3♥, 2♥, A♥
        // Układ: Straight Flush
        List<Card> test2 = new ArrayList<>(List.of(
                new Card(CardValue.ACE, CardColor.HEARTS), new Card(CardValue.TWO, CardColor.HEARTS),
                new Card(CardValue.THREE, CardColor.HEARTS), new Card(CardValue.FOUR, CardColor.HEARTS),
                new Card(CardValue.FIVE, CardColor.HEARTS), new Card(CardValue.JACK, CardColor.CLUBS),
                new Card(CardValue.KING, CardColor.DIAMONDS)
        ));

        // 3. Zwykły Straight Flush (Poker 7-J)
        // Oczekiwane 5 kart: J♦, 10♦, 9♦, 8♦, 7♦
        // Układ: Straight Flush
        List<Card> test3 = new ArrayList<>(List.of(
                new Card(CardValue.SEVEN, CardColor.DIAMONDS), new Card(CardValue.EIGHT, CardColor.DIAMONDS),
                new Card(CardValue.NINE, CardColor.DIAMONDS), new Card(CardValue.TEN, CardColor.DIAMONDS),
                new Card(CardValue.JACK, CardColor.DIAMONDS), new Card(CardValue.ACE, CardColor.CLUBS),
                new Card(CardValue.TWO, CardColor.SPADES)
        ));

        // 4. Pułapka: Straight i Flush na stole, ale to NIE JEST Straight Flush
        // Oczekiwane 5 kart: A♥, K♥, Q♥, J♥, 2♥ (Wybiera po prostu Flusha, bo najsilniejszy)
        // Układ: Flush
        List<Card> test4 = new ArrayList<>(List.of(
                new Card(CardValue.ACE, CardColor.HEARTS), new Card(CardValue.KING, CardColor.HEARTS),
                new Card(CardValue.QUEEN, CardColor.HEARTS), new Card(CardValue.JACK, CardColor.HEARTS),
                new Card(CardValue.TWO, CardColor.HEARTS), new Card(CardValue.TEN, CardColor.CLUBS),
                new Card(CardValue.NINE, CardColor.SPADES)
        ));

        // 5. Four of a Kind (Kareta) + Para (Algorytm musi zignorować parę i wziąć najwyższy Kicker)
        // Oczekiwane 5 kart: Q♠, Q♥, Q♦, Q♣, A♣
        // Układ: Four of a Kind
        List<Card> test5 = new ArrayList<>(List.of(
                new Card(CardValue.QUEEN, CardColor.SPADES), new Card(CardValue.QUEEN, CardColor.HEARTS),
                new Card(CardValue.QUEEN, CardColor.DIAMONDS), new Card(CardValue.QUEEN, CardColor.CLUBS),
                new Card(CardValue.SIX, CardColor.SPADES), new Card(CardValue.SIX, CardColor.HEARTS),
                new Card(CardValue.ACE, CardColor.CLUBS)
        ));

        // 6. Dwie trójki (Pułapka na Full House - musi wziąć wyższą trójkę, a z niższej zrobić parę)
        // Oczekiwane 5 kart: 8♣, 8♦, 8♥, 5♠, 5♣
        // Układ: Full House
        List<Card> test6 = new ArrayList<>(List.of(
                new Card(CardValue.EIGHT, CardColor.CLUBS), new Card(CardValue.EIGHT, CardColor.DIAMONDS),
                new Card(CardValue.EIGHT, CardColor.HEARTS), new Card(CardValue.FIVE, CardColor.SPADES),
                new Card(CardValue.FIVE, CardColor.CLUBS), new Card(CardValue.FIVE, CardColor.HEARTS),
                new Card(CardValue.TWO, CardColor.SPADES)
        ));

        // 7. Full House ze zduplikowanymi parami (Trójka + Dwie Różne Pary)
        // Oczekiwane 5 kart: Q♠, Q♥, Q♦, 9♣, 9♠ (Musi odrzucić parę szóstek)
        // Układ: Full House
        List<Card> test7 = new ArrayList<>(List.of(
                new Card(CardValue.QUEEN, CardColor.SPADES), new Card(CardValue.QUEEN, CardColor.HEARTS),
                new Card(CardValue.QUEEN, CardColor.DIAMONDS), new Card(CardValue.NINE, CardColor.CLUBS),
                new Card(CardValue.NINE, CardColor.SPADES), new Card(CardValue.SIX, CardColor.HEARTS),
                new Card(CardValue.SIX, CardColor.CLUBS)
        ));

        // 8. 7 kart w tym samym kolorze (Musi uciąć do 5 najsilniejszych)
        // Oczekiwane 5 kart: A♣, J♣, 9♣, 7♣, 5♣
        // Układ: Flush
        List<Card> test8 = new ArrayList<>(List.of(
                new Card(CardValue.ACE, CardColor.CLUBS), new Card(CardValue.JACK, CardColor.CLUBS),
                new Card(CardValue.NINE, CardColor.CLUBS), new Card(CardValue.SEVEN, CardColor.CLUBS),
                new Card(CardValue.FIVE, CardColor.CLUBS), new Card(CardValue.THREE, CardColor.CLUBS),
                new Card(CardValue.TWO, CardColor.CLUBS)
        ));

        // 9. Długi Strit z 6 kart (Musi uciąć do 5 najwyższych)
        // Oczekiwane 5 kart: 9♥, 8♣, 7♦, 6♠, 5♥
        // Układ: Straight
        List<Card> test9 = new ArrayList<>(List.of(
                new Card(CardValue.NINE, CardColor.HEARTS), new Card(CardValue.EIGHT, CardColor.CLUBS),
                new Card(CardValue.SEVEN, CardColor.DIAMONDS), new Card(CardValue.SIX, CardColor.SPADES),
                new Card(CardValue.FIVE, CardColor.HEARTS), new Card(CardValue.FOUR, CardColor.CLUBS),
                new Card(CardValue.KING, CardColor.SPADES)
        ));

        // 10. Baby Straight bez koloru (Zwykły strit A-5)
        // Oczekiwane 5 kart: 5♣, 4♥, 3♠, 2♦, A♣
        // Układ: Straight
        List<Card> test10 = new ArrayList<>(List.of(
                new Card(CardValue.ACE, CardColor.CLUBS), new Card(CardValue.TWO, CardColor.DIAMONDS),
                new Card(CardValue.THREE, CardColor.SPADES), new Card(CardValue.FOUR, CardColor.HEARTS),
                new Card(CardValue.FIVE, CardColor.CLUBS), new Card(CardValue.TEN, CardColor.HEARTS),
                new Card(CardValue.KING, CardColor.DIAMONDS)
        ));

        // 11. Strit Broadway ze zduplikowanym Królem
        // Oczekiwane 5 kart: A♠, K♥, Q♦, J♠, 10♥
        // Układ: Straight
        List<Card> test11 = new ArrayList<>(List.of(
                new Card(CardValue.ACE, CardColor.SPADES), new Card(CardValue.KING, CardColor.HEARTS),
                new Card(CardValue.KING, CardColor.CLUBS), new Card(CardValue.QUEEN, CardColor.DIAMONDS),
                new Card(CardValue.JACK, CardColor.SPADES), new Card(CardValue.TEN, CardColor.HEARTS),
                new Card(CardValue.TWO, CardColor.CLUBS)
        ));

        // 12. Zwykła Trójka z wysokimi Kickerami
        // Oczekiwane 5 kart: K♠, K♥, K♦, A♣, J♥
        // Układ: Three of a Kind
        List<Card> test12 = new ArrayList<>(List.of(
                new Card(CardValue.KING, CardColor.SPADES), new Card(CardValue.KING, CardColor.HEARTS),
                new Card(CardValue.KING, CardColor.DIAMONDS), new Card(CardValue.ACE, CardColor.CLUBS),
                new Card(CardValue.JACK, CardColor.HEARTS), new Card(CardValue.NINE, CardColor.SPADES),
                new Card(CardValue.TWO, CardColor.DIAMONDS)
        ));

        // 13. Pułapka: Trzy pary na stole (Musi odrzucić najsłabszą parę i dobrać Kickera)
        // Oczekiwane 5 kart: 10♥, 10♣, 7♦, 7♠, A♠
        // Układ: Two Pair
        List<Card> test13 = new ArrayList<>(List.of(
                new Card(CardValue.TEN, CardColor.HEARTS), new Card(CardValue.TEN, CardColor.CLUBS),
                new Card(CardValue.SEVEN, CardColor.DIAMONDS), new Card(CardValue.SEVEN, CardColor.SPADES),
                new Card(CardValue.FOUR, CardColor.HEARTS), new Card(CardValue.FOUR, CardColor.CLUBS),
                new Card(CardValue.ACE, CardColor.SPADES)
        ));

        // 14. Zwykłe Dwie Pary
        // Oczekiwane 5 kart: 8♠, 8♥, 5♣, 5♦, A♠
        // Układ: Two Pair
        List<Card> test14 = new ArrayList<>(List.of(
                new Card(CardValue.EIGHT, CardColor.SPADES), new Card(CardValue.EIGHT, CardColor.HEARTS),
                new Card(CardValue.FIVE, CardColor.CLUBS), new Card(CardValue.FIVE, CardColor.DIAMONDS),
                new Card(CardValue.ACE, CardColor.SPADES), new Card(CardValue.KING, CardColor.HEARTS),
                new Card(CardValue.QUEEN, CardColor.DIAMONDS)
        ));

        // 15. Zwykła Para
        // Oczekiwane 5 kart: J♠, J♣, A♥, K♦, 8♠
        // Układ: Pair
        List<Card> test15 = new ArrayList<>(List.of(
                new Card(CardValue.JACK, CardColor.SPADES), new Card(CardValue.JACK, CardColor.CLUBS),
                new Card(CardValue.ACE, CardColor.HEARTS), new Card(CardValue.KING, CardColor.DIAMONDS),
                new Card(CardValue.EIGHT, CardColor.SPADES), new Card(CardValue.FIVE, CardColor.CLUBS),
                new Card(CardValue.TWO, CardColor.HEARTS)
        ));

        // 16. Najniższa możliwa Kareta
        // Oczekiwane 5 kart: 2♠, 2♥, 2♦, 2♣, 5♦
        // Układ: Four of a Kind
        List<Card> test16 = new ArrayList<>(List.of(
                new Card(CardValue.TWO, CardColor.SPADES), new Card(CardValue.TWO, CardColor.HEARTS),
                new Card(CardValue.TWO, CardColor.DIAMONDS), new Card(CardValue.TWO, CardColor.CLUBS),
                new Card(CardValue.THREE, CardColor.SPADES), new Card(CardValue.FOUR, CardColor.HEARTS),
                new Card(CardValue.FIVE, CardColor.DIAMONDS)
        ));

        // 17. High Card (Dziurawy strit bez par, najgorszy scenariusz)
        // Oczekiwane 5 kart: K♠, J♥, 9♦, 7♣, 5♠
        // Układ: High Card
        List<Card> test17 = new ArrayList<>(List.of(
                new Card(CardValue.KING, CardColor.SPADES), new Card(CardValue.JACK, CardColor.HEARTS),
                new Card(CardValue.NINE, CardColor.DIAMONDS), new Card(CardValue.SEVEN, CardColor.CLUBS),
                new Card(CardValue.FIVE, CardColor.SPADES), new Card(CardValue.FOUR, CardColor.HEARTS),
                new Card(CardValue.TWO, CardColor.CLUBS)
        ));

        // 18. Pełna dominacja asów, ale to tylko wysoka karta
        // Oczekiwane 5 kart: A♠, J♣, 9♦, 8♥, 3♠
        // Układ: High Card
        List<Card> test18 = new ArrayList<>(List.of(
                new Card(CardValue.ACE, CardColor.SPADES), new Card(CardValue.JACK, CardColor.CLUBS),
                new Card(CardValue.NINE, CardColor.DIAMONDS), new Card(CardValue.EIGHT, CardColor.HEARTS),
                new Card(CardValue.THREE, CardColor.SPADES), new Card(CardValue.TWO, CardColor.HEARTS),
                new Card(CardValue.FOUR, CardColor.CLUBS)
        ));

        // 19. Flush vs Straight Flush Trap #2 (Kolor z Asa, ale osobny mały strit)
        // Oczekiwane 5 kart: A♠, 9♠, 8♠, 3♠, 2♠
        // Układ: Flush
        List<Card> test19 = new ArrayList<>(List.of(
                new Card(CardValue.ACE, CardColor.SPADES), new Card(CardValue.NINE, CardColor.SPADES),
                new Card(CardValue.EIGHT, CardColor.SPADES), new Card(CardValue.THREE, CardColor.SPADES),
                new Card(CardValue.TWO, CardColor.SPADES), new Card(CardValue.FOUR, CardColor.HEARTS),
                new Card(CardValue.FIVE, CardColor.DIAMONDS)
        ));

        // 20. Strit w którym karty ułożone są w liście losowo (Test sortowania)
        // Oczekiwane 5 kart: 10♠, 9♥, 8♦, 7♣, 6♠
        // Układ: Straight
        List<Card> test20 = new ArrayList<>(List.of(
                new Card(CardValue.EIGHT, CardColor.DIAMONDS), new Card(CardValue.SIX, CardColor.SPADES),
                new Card(CardValue.TEN, CardColor.SPADES), new Card(CardValue.SEVEN, CardColor.CLUBS),
                new Card(CardValue.NINE, CardColor.HEARTS), new Card(CardValue.TWO, CardColor.HEARTS),
                new Card(CardValue.THREE, CardColor.CLUBS)
        ));


        //Hand handstr = CardEvaluater.evaluate(test7);
        //System.out.println(handstr.toString());

        // 21. PRE-FLOP (2 karty) - Kieszonkowe Asy
// Oczekiwane 2 karty: A♠, A♥
// Cel: Sprawdzenie, czy algorytm nie wywali IndexOutOfBounds próbując dobrać kickery do 5 kart.
        List<Card> test21 = new ArrayList<>(List.of(
                new Card(CardValue.ACE, CardColor.SPADES), new Card(CardValue.ACE, CardColor.HEARTS)
        ));

// 22. PRE-FLOP (2 karty) - Wysoka karta
// Oczekiwane 2 karty: K♠, 2♥
// Cel: Test High Card na minimalnej możliwej puli kart.
        List<Card> test22 = new ArrayList<>(List.of(
                new Card(CardValue.KING, CardColor.SPADES), new Card(CardValue.TWO, CardColor.HEARTS)
        ));

// 23. FLOP (5 kart) - Gotowy Full House
// Oczekiwane 5 kart: Q♥, Q♦, Q♣, 4♠, 4♥
// Cel: Standardowy test na dokładne 5 kart w puli - ani jednej do odrzucenia.
        List<Card> test23 = new ArrayList<>(List.of(
                new Card(CardValue.QUEEN, CardColor.HEARTS), new Card(CardValue.QUEEN, CardColor.DIAMONDS),
                new Card(CardValue.QUEEN, CardColor.CLUBS), new Card(CardValue.FOUR, CardColor.SPADES),
                new Card(CardValue.FOUR, CardColor.HEARTS)
        ));

// 24. FLOP (5 kart) - Złudzenie koloru (Tylko 4 kiery)
// Oczekiwane 5 kart: K♠, 5♥, 4♥, 3♥, 2♥
// Cel: Upewnienie się, że metoda od koloru nie łapie fałszywego tropu na Flopie.
// Wynik powinien być: HIGH_CARD
        List<Card> test24 = new ArrayList<>(List.of(
                new Card(CardValue.KING, CardColor.SPADES), new Card(CardValue.FIVE, CardColor.HEARTS),
                new Card(CardValue.FOUR, CardColor.HEARTS), new Card(CardValue.THREE, CardColor.HEARTS),
                new Card(CardValue.TWO, CardColor.HEARTS)
        ));

// 25. TURN (6 kart) - Strit 6-kartowy (od 2 do 7)
// Oczekiwane 5 kart: 7♠, 6♣, 5♥, 4♦, 3♠
// Cel: Wymuszenie ucięcia strita o dokładnie jedną kartę (dwójkę) w fazie Turn.
        List<Card> test25 = new ArrayList<>(List.of(
                new Card(CardValue.SEVEN, CardColor.SPADES), new Card(CardValue.SIX, CardColor.CLUBS),
                new Card(CardValue.FIVE, CardColor.HEARTS), new Card(CardValue.FOUR, CardColor.DIAMONDS),
                new Card(CardValue.THREE, CardColor.SPADES), new Card(CardValue.TWO, CardColor.CLUBS)
        ));

// 26. Ekstremalny krawężnik (4 karty) - Sama Kareta bez żadnego kickera
// Oczekiwane 4 karty: 9♠, 9♥, 9♦, 9♣
// Cel: Jeśli w grze błąd wyśle uszkodzoną tablicę z 4 kartami, ewaluator Karet musi zwrócić po prostu 4 karty, a nie zawiesić cały serwer szukając brakującego kickera.
        List<Card> test26 = new ArrayList<>(List.of(
                new Card(CardValue.NINE, CardColor.SPADES), new Card(CardValue.NINE, CardColor.HEARTS),
                new Card(CardValue.NINE, CardColor.DIAMONDS), new Card(CardValue.NINE, CardColor.CLUBS)
        ));
        List<List<Card>> wszystkieTesty = List.of(
                test1, test2, test3, test4, test5, test6, test7, test8, test9, test10,
                test11, test12, test13, test14, test15, test16, test17, test18, test19, test20
        );

        List<List<Card>> wszystkieTesty2 = List.of(
                test21,test22,test23,test24,test25,test26
        );

        int i=1;
        for(List<Card> pojTest:wszystkieTesty){
            System.out.printf("-----------------------%d------------------\n",i++);
            Hand handstr = CardEvaluater.evaluate(pojTest);
            System.out.println(handstr.toString());
        }

        for(List<Card> pojTest:wszystkieTesty2){
            System.out.printf("-----------------------%d------------------\n",i++);
            Hand handstr = CardEvaluater.evaluate(pojTest);
            System.out.println(handstr.toString());
        }

    }
}
