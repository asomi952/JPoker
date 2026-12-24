package szogun.inc.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import szogun.inc.dto.*;
import szogun.inc.service.TableManager;

import java.util.List;

@RestController
@RequestMapping(path = "/tables")
public class TableController {
    private final TableManager tableManager;

    public TableController(TableManager tableManager) {
        this.tableManager = tableManager;
    }


    @PostMapping(path = "/{gameId}/join")
    public ResponseEntity<Void> joinTable(@PathVariable int gameId, @RequestBody UserIdRequest userIdRequest){
        tableManager.addPlayer(gameId, userIdRequest);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping
    public ResponseEntity<TableIdResponse> createTable(@RequestBody PokerTableRequest pokerTableRequest){
        TableIdResponse tableIdResponse = tableManager.createPokerTable(pokerTableRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(tableIdResponse);
    }

    @GetMapping
    public ResponseEntity<List<PokerTableHeaderResponse>> showPokerTables(){
        return ResponseEntity.status(HttpStatus.OK).body(tableManager.showPokerTables());
    }

    @PostMapping(path = "/{id}/start")
    public ResponseEntity<Void> startPokerTableGame(@PathVariable int id){
        tableManager.tableInit(id);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PostMapping(path = "/{gameId}/action")
    public ResponseEntity<Void> getActionRequest(@RequestBody ActionRequest actionRequest, @PathVariable int gameId){
        tableManager.gameAction(actionRequest,gameId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @GetMapping(path = "/{tableId}/hand/{userId}")
    public ResponseEntity<PrivateCardsResponse> showPlayerCards(@PathVariable int tableId, @PathVariable int userId){
        return ResponseEntity.status(HttpStatus.OK).body(tableManager.getPrivateCards(tableId, userId));
    }

    @GetMapping(path = "/{tableId}")
    public ResponseEntity<TableStateResponse> showTable(@PathVariable int tableId){
        return ResponseEntity.status(HttpStatus.OK).body(tableManager.showPokerTable(tableId));
    }

}
