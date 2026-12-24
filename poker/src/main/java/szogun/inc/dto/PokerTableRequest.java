package szogun.inc.dto;

import java.util.List;

public record PokerTableRequest(List<Integer> playersId, int bigBlind, int smallBlind, int indexOfDealer) {
}
