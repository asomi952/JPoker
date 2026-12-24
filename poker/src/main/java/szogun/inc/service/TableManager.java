package szogun.inc.service;

import org.springframework.stereotype.Service;
import szogun.inc.dto.*;
import szogun.inc.logic.PokerTable;
import szogun.inc.models.Player;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class TableManager {
    private final UserManager userManager;
    private final HashMap<Integer, PokerTable> pokerTableHashMap;

    public TableManager(UserManager userManager) {
        pokerTableHashMap = new HashMap<>();
        this.userManager = userManager;
    }

    public void tableInit(int gameId){
        pokerTableHashMap.get(gameId).init();
    }

    public TableIdResponse createPokerTable(PokerTableRequest pokerTableRequest){
        List<Player> playerList = userManager.getPlayerList().stream()
                .filter(n-> pokerTableRequest.playersId().contains(n.getId()))
                .collect(Collectors.toList());
        PokerTable pokerTable = new PokerTable(playerList, pokerTableRequest.bigBlind(), pokerTableRequest.smallBlind(), pokerTableRequest.indexOfDealer());
        pokerTableHashMap.put(pokerTable.getId(),pokerTable);
        return new TableIdResponse(pokerTable.getId());
    }

    private Player getPlayer(int playerId, int gameId){
        PokerTable pokerTable = pokerTableHashMap.get(gameId);
        return pokerTable.getPlayers().stream()
                .filter(n->n.getId()==playerId)
                .findAny().orElse(null);
    }

    public void gameAction(ActionRequest actionRequest, int gameId){
        Player actionPlayer = getPlayer(actionRequest.playerId(),gameId);
        findPokerTable(gameId).bet(actionPlayer, actionRequest.money(), actionRequest.actionType());
    }

    public void addPlayer(int gameId, UserIdRequest userIdResponse){
        findPokerTable(gameId).addPlayer(userManager.getPlayer(userIdResponse.userId()));
    }

    public List<PokerTableHeaderResponse> showPokerTables(){
        List<PokerTableHeaderResponse> pokerTableList = new ArrayList<>();
        for(Map.Entry<Integer,PokerTable> entry : pokerTableHashMap.entrySet()){
            PokerTable pokerTable = entry.getValue();
            List<String> playersName = pokerTable.getPlayers().stream()
                    .map(Player::getName).collect(Collectors.toList());
            PokerTableHeaderResponse pokerTableHeaderResponse = new PokerTableHeaderResponse(pokerTable.getId(),playersName,pokerTable.getBigBlind(),pokerTable.getSmallBlind(),pokerTable.getCurrentPhase());
            pokerTableList.add(pokerTableHeaderResponse);
        }
        return  pokerTableList;
    }

    public PokerTable findPokerTable(int id){
        return pokerTableHashMap.get(id);
    }

    public PrivateCardsResponse getPrivateCards(int gameId, int playerId){
        return new PrivateCardsResponse(getPlayer(playerId,gameId).getHand());
    }

    public TableStateResponse showPokerTable(int id){
        PokerTable pokerTable = pokerTableHashMap.get(id);
        return mapPokerTableToRequest(pokerTable);
    }

    private TableStateResponse mapPokerTableToRequest(PokerTable pokerTable){
        List<Integer> playerIds = pokerTable.getPlayers().stream()
                .map(Player::getId).collect(Collectors.toList());
        List<Integer> winnerIds = pokerTable.getWinner().stream()
                .map(Player::getId).collect(Collectors.toList());
        return new TableStateResponse(pokerTable.getCommunityCards(),pokerTable.getIndexOfCurrentPlayer(),pokerTable.getStake(),pokerTable.getId(),pokerTable.getIndexOfDealer(),pokerTable.getBigBlind(),pokerTable.getSmallBlind(),pokerTable.getCurrentPhase(),winnerIds,playerIds);
    }

}
