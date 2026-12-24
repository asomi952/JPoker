package szogun.inc.dto;

import szogun.inc.models.Card;
import szogun.inc.models.Phase;

import java.util.List;

public record TableStateResponse(List<Card> communityCards, int currentPlayerIndex, int stake, int id, int indexOfDealer,
                                 int bigBlind, int smallBlind, Phase currentPhase, List<Integer> winnersId, List<Integer> playersId) {
}
