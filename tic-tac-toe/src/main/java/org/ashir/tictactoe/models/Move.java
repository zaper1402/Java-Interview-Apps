package org.ashir.tictactoe.models;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Move {
    @Column(name = "row_index")
    private int row;
    @Column(name = "col_index")
    private int col;
}
