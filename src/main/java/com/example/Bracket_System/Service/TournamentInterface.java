package com.example.Bracket_System.Service;
import com.example.Bracket_System.DTO.MatchDTO;
import com.example.Bracket_System.Model.Player;
import com.example.Bracket_System.DTO.PlayerDTO;
import java.util.List;

public interface TournamentInterface {

    List<PlayerDTO> getAllPlayers();

    List<MatchDTO> getAllMatches();

    MatchDTO processQueue(List<Player> queue);

    PlayerDTO addPlayer(String playerName);

    void determineWinner(Player playerOne, Player playerTwo);

    void runGame();
}