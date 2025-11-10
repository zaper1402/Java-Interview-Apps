package org.ashir.tictactoe.models;


import jakarta.persistence.*;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@Table(name = "board")
public class Board {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private int rows;
    private int cols;
    @Transient
    private char[][] grid = new char[rows][cols];

    @ElementCollection
    private List<Move> player1Moves = new ArrayList<>();
    @ElementCollection
    private List<Move> player2Moves = new ArrayList<>();

}


