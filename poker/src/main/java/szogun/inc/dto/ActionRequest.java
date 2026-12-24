package szogun.inc.dto;

import szogun.inc.models.ActionType;

public record ActionRequest(int playerId, int money, ActionType actionType) {
}
