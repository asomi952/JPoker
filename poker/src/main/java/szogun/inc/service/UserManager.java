package szogun.inc.service;

import org.springframework.stereotype.Service;
import szogun.inc.dto.UserIdResponse;
import szogun.inc.dto.MoneyRequest;
import szogun.inc.dto.UserNameIdResponse;
import szogun.inc.models.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserManager {
    private final List<Player> playerList = new ArrayList<>();

    public Player getPlayer(int id){
        return playerList.stream()
                .filter(n->n.getId()==id)
                .findAny().orElse(null);
    }

    public void setMoney(int userId,MoneyRequest moneyRequest){
        getPlayer(userId).setMoney(moneyRequest.money());
    }

    public void addMoney(int userId,MoneyRequest moneyRequest){
        getPlayer(userId).addMoney(moneyRequest.money());
    }

    public List<UserNameIdResponse> getPlayerListResponse() {
        return playerList.stream()
                .map(n-> new UserNameIdResponse(n.getId(),n.getName()))
                .collect(Collectors.toList());
    }

    public List<Player> getPlayerList(){
        return playerList;
    }

    public UserIdResponse createPlayer(String name, int money){
        Player player = new Player(name,money);
        playerList.add(player);
        return new UserIdResponse(player.getId());
    }

}
