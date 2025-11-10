package org.ashir.tictactoe.repositories;


import org.ashir.tictactoe.models.Player;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BoardRepository extends JpaRepository<Player, Integer> {
}
