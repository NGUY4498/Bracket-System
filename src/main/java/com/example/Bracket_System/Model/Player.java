package com.example.Bracket_System.Model;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;



/**
 * Each player has a name and a status indicating their current
 * state in the tournament (WINNER, LOSER, ELIMINATED)
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Player {
    private int userID;
    private String playerName;
    private Status status;

    public Player(String playerName) {
        this.playerName = playerName;
        this.status = Status.WINNER;
    }
}