package com.example.playercrud.service;

import com.example.playercrud.entity.Player;
import com.example.playercrud.repository.PlayerRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PlayerService {

    @Autowired
    private PlayerRepository repository;

    public Player savePlayer(Player player) {
        return repository.save(player);
    }

    public List<Player> getAllPlayers() {
        return repository.findAll();
    }

    public Player getPlayerById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Player updatePlayer(Long id, Player updatedPlayer) {
        Player player = repository.findById(id).orElse(null);

        if (player != null) {
            player.setPlayerName(updatedPlayer.getPlayerName());
            player.setPlayerTeamName(updatedPlayer.getPlayerTeamName());
            player.setPlayerGameName(updatedPlayer.getPlayerGameName());
            return repository.save(player);
        }
        return null;
    }

    public String deletePlayer(Long id) {
        repository.deleteById(id);
        return "Player deleted with id: " + id;
    }
}