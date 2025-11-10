package org.ashir.tictactoe.models;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.ashir.tictactoe.enums.GameStatus;

import java.util.ArrayList;
import java.util.List;

@Entity
@Data
@Table(name = "game")
public class Game {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @OneToOne(cascade = CascadeType.ALL, optional = false)
    @JoinColumn(name = "board_id")
    private Board board;
    @OneToMany(cascade = CascadeType.ALL)
    private List<Player> players = new ArrayList<>();
    private int currentPlayerIndex;
    @Enumerated(EnumType.STRING)
    private GameStatus status;
}
