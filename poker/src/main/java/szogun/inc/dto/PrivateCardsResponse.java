package szogun.inc.dto;

import szogun.inc.models.Card;

import java.util.List;

public record PrivateCardsResponse(List<Card> privateCards) {
}
