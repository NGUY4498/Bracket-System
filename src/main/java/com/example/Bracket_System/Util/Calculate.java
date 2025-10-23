package com.example.Bracket_System.Util;

public class Calculate {
    /**
     * This function calculates the number of byes of a tournament.
     * Equation: 2^(Log2(n)) - total players.
     * Where n is the total of players.
     * @param totalPlayers the total amount of players in a single tournament
     * @return the total byes
     */
    public int numberOfByes(int totalPlayers){
        return (int)(Math.pow(2, (int)(Math.log(totalPlayers) / Math.log(2) + 0.999999999)) - totalPlayers);
    }
}
