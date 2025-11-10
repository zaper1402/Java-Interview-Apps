package org.ashir.tictactoe.services;


import org.ashir.tictactoe.dto.GameRespDto;
import org.ashir.tictactoe.dto.PlayerReqDto;
import org.ashir.tictactoe.enums.GameStatus;
import org.ashir.tictactoe.models.Board;
import org.ashir.tictactoe.models.Game;
import org.ashir.tictactoe.models.Move;
import org.ashir.tictactoe.models.Player;
import org.ashir.tictactoe.repositories.GameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GameService {

    @Autowired
    private GameRepository gameRepository;


    public GameRespDto makeMove(int gameId, int playerId, int row, int col) throws Exception {
        GameRespDto response = new GameRespDto();
        response.setGameId(gameId);
        Game data = gameRepository.findById(gameId).orElse(null);
        if(data == null) {
            throw new Exception("Game not found");
        }
        Board board = data.getBoard();
        if(board == null) {
            throw new Exception("Board not found");
        }
        Player player = data.getPlayers().stream()
            .filter(p -> p.getId() == playerId)
            .findFirst()
            .orElse(null);

        int index = data.getPlayers().indexOf(player);

        if(board.getGrid()[row][col] != 0) {
            throw new Exception("Cell already occupied");
        }

        //add the move to player array
        if(index == 0) {
            board.getPlayer1Moves().add(new Move(row, col));
            board.getGrid()[row][col] = (char) playerId;
        } else if(index == 1) {
            board.getPlayer2Moves().add(new Move(row,col));
            board.getGrid()[row][col] = (char) playerId;
        } else {
            throw new Exception("Invalid player");
        }

        GameStatus status = GameStatus.IN_PROGRESS;
        int winner = checkWinner(board, data.getPlayers());
        if(winner == -2) {
            status = GameStatus.DRAW;
        } else if(winner != -1) {
            status = GameStatus.COMPLETED;
        }

        data.setStatus(status);
        gameRepository.save(data);
        return response;
    }

    public int checkWinner(Board board, List<Player> playerList) {
        int count = 0;
        // Check rows and columns
        for (int i = 0; i < board.getRows(); i++) {
            if (board.getGrid()[i][0] != 0 && board.getGrid()[i][0] == board.getGrid()[i][1] && board.getGrid()[i][1] == board.getGrid()[i][2]) {
                count++;
                return board.getGrid()[i][0];
            }
            if (board.getGrid()[0][i] != 0 && board.getGrid()[0][i] == board.getGrid()[1][i] && board.getGrid()[1][i] == board.getGrid()[2][i]) {
                count++;
                return board.getGrid()[0][i];
            }
        }
        // Check diagonals
        if (board.getGrid()[0][0] != 0 && board.getGrid()[0][0] == board.getGrid()[1][1] && board.getGrid()[1][1] == board.getGrid()[2][2]) {
            count++;
            return board.getGrid()[0][0];
        }
        if (board.getGrid()[0][2] != 0 && board.getGrid()[0][2] == board.getGrid()[1][1] && board.getGrid()[1][1] == board.getGrid()[2][0]) {
            count++;
            return board.getGrid()[0][2];
        }
        // No winner
        return count!= 9 ? -1: -2;
    }

    public GameRespDto createNewGame(PlayerReqDto players) throws Exception {
        Game game = new Game();
        game.setStatus(GameStatus.IN_PROGRESS);
        game.setCurrentPlayerIndex(0);

        Board board = new Board();
        board.setRows(3);
        board.setCols(3);

        game.setBoard(board);

        if(players.players.size() != 2) {
            throw new Exception("Exactly two players are required");
        }

        Player player1 = new Player();
        player1.setName(players.players.get(0).name);
        Player player2 = new Player();
        player2.setName(players.players.get(1).name);
        game.getPlayers().add(player1);
        game.getPlayers().add(player2);

        gameRepository.save(game);
        return new GameRespDto(game);
    }
}
