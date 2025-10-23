package com.example.Bracket_System.DTO;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MatchDTO {
    private int matchId;
    private String playerA;
    private String playerB;
    private String winner;
}