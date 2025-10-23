package com.example.Bracket_System.Service.Impl;

import com.example.Bracket_System.DTO.MatchDTO;
import com.example.Bracket_System.DTO.PlayerDTO;
import com.example.Bracket_System.Model.Player;
import com.example.Bracket_System.Service.TournamentInterface;

import java.util.List;

public class SingleEliminationService implements TournamentInterface {

    @Override
    public List<PlayerDTO> getAllPlayers() {
        return List.of();
    }

    @Override
    public List<MatchDTO> getAllMatches() {
        return List.of();
    }

    @Override
    public MatchDTO processQueue(List<Player> queue) {
        return null;
    }

    @Override
    public PlayerDTO addPlayer(String playerName) {
        return null;
    }

    @Override
    public void determineWinner(Player playerOne, Player playerTwo) {

    }

    @Override
    public void runGame() {

    }
}
