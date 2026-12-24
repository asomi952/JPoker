package szogun.inc.dto;

import szogun.inc.models.Phase;

import java.util.List;

public record PokerTableHeaderResponse(int gameId, List<String> playersName, int bigBlind, int smallBlind, Phase phase){
}
