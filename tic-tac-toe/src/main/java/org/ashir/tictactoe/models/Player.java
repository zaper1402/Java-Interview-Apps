package org.ashir.tictactoe.models;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "player")
public class Player {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    private String name;

}
