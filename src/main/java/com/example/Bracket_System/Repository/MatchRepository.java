package com.example.Bracket_System.Repository;

import com.example.Bracket_System.Model.Match;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MatchRepository extends JpaRepository<Match,Integer> {
}
