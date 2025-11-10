package org.ashir.tictactoe.enums;

import lombok.Getter;

@Getter
public enum GameStatus {
    IN_PROGRESS(0),
    DRAW(1),
    COMPLETED(2);


    private final int status;

    GameStatus(int status) {
        this.status = status;
    }


}
