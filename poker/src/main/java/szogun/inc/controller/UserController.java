package szogun.inc.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import szogun.inc.dto.UserIdResponse;
import szogun.inc.dto.MoneyRequest;
import szogun.inc.dto.UserNameIdResponse;
import szogun.inc.dto.UserRequest;
import szogun.inc.service.UserManager;

import java.util.List;

@RestController
@RequestMapping(path = "/users")
public class UserController {
    private final UserManager userManager;

    public UserController(UserManager userManager) {
        this.userManager = userManager;
    }

    @PostMapping
    public ResponseEntity<UserIdResponse> createUser(@RequestBody UserRequest userRequest){
        UserIdResponse userIdResponse = userManager.createPlayer(userRequest.name(), userRequest.money());
        return ResponseEntity.status(HttpStatus.CREATED).body(userIdResponse);
    }

    @GetMapping
    public ResponseEntity<List<UserNameIdResponse>> showPlayers(){
        return ResponseEntity.status(HttpStatus.OK).body(userManager.getPlayerListResponse());
    }

    @PostMapping(path = "/{userId}/money")
    public ResponseEntity<Void> addMoney(@RequestBody MoneyRequest moneyRequest, @PathVariable int userId){
        userManager.addMoney(userId, moneyRequest);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping(path = "/{userId}/money")
    public ResponseEntity<Void> setMoney(@RequestBody MoneyRequest moneyRequest, @PathVariable int userId){
        userManager.setMoney(userId, moneyRequest);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

}
