package com.example.Bracket_System.Repository;
import com.example.Bracket_System.Model.Match;
import com.example.Bracket_System.Model.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface PlayerRepository extends JpaRepository<Player, Integer> {

}
