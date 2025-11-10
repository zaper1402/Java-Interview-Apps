package org.ashir.tictactoe.controllers;


import lombok.extern.slf4j.Slf4j;
import org.ashir.tictactoe.dto.GameRespDto;
import org.ashir.tictactoe.dto.PlayerReqDto;
import org.ashir.tictactoe.services.GameService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@Slf4j
@RestController
@RequestMapping("/api/games")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class GameController {

    @Autowired
    private GameService gameService;

    @PostMapping("/{gameId}/move")
    public ResponseEntity<Object> makeMove(
            @PathVariable int gameId,
            @RequestParam int playerId,
            @RequestParam int row,
            @RequestParam int col
    ) {
        log.info("API Request - makeMove: gameId={}, playerId={}, row={}, col={}", gameId, playerId, row, col);
        try {
            GameRespDto resp = gameService.makeMove(gameId, playerId, row, col);
            log.info("API Response - makeMove: Success for gameId={}", gameId);
            return ResponseEntity.ok(resp);
        } catch (Exception e) {
            log.error("API Error - makeMove: gameId={}, error={}", gameId, e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getCause());
        }
    }

    @PostMapping("/newGame")
    public ResponseEntity<Object> newGame(@RequestBody PlayerReqDto players) {
        log.info("API Request - newGame: players={}", players);
        try {
            GameRespDto resp = gameService.createNewGame(players);
            log.info("API Response - newGame: Success, gameId={}", resp.getGameId());
            return ResponseEntity.ok(resp);
        } catch (Exception e) {
            log.error("API Error - newGame: error={}", e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getCause());
        }
    }
}
