package org.ashir.tictactoe.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.ashir.tictactoe.enums.GameStatus;
import org.ashir.tictactoe.models.Game;

import java.util.List;
import java.util.stream.Collectors;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GameRespDto {
    private int gameId;
    private GameStatus status;
    private String winner;
    private char[][] board;
    private List<PlayerData> players;

    public GameRespDto(Game game) {
        this.setGameId(game.getId());
        this.setStatus(game.getStatus());
        this.setBoard(game.getBoard().getGrid());
        this.setPlayers(game.getPlayers().stream()
                .map(player -> new PlayerData(player.getId(),player.getName()))
                .collect(Collectors.toList()));
    }
}

