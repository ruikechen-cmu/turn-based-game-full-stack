package com.rick.santorini;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class GameIntegrationTest {
    private Game game;
    private Player player1;
    private Player player2;

    @BeforeEach
    public void setup() {
        player1 = new Player("Player A");
        player2 = new Player("Player B");
        game = new Game(player1, player2);

        // Initialize workers
        player1.addWorker(new Worker(player1, 0, 0), 0);
        player1.addWorker(new Worker(player1, 1, 1), 1);
        player2.addWorker(new Worker(player2, 4, 4), 0);
        player2.addWorker(new Worker(player2, 3, 3), 1);
    }

    @Test
    public void testGameSequence_Player1WinsByReachingLevel3At_2_2() {
        // Step 1: Player 1 moves Worker 2 towards (2,2) and starts building
        assertTrue(game.moveWorker(1, 1, 2)); // Player 1's worker 2 moves to (1,2)
        assertTrue(game.build(1, 2, 2)); // Build at (2,2) to level 1

        game.switchPlayer();
        assertTrue(game.moveWorker(1, 3, 2)); // Player 2's worker 2 moves to (3,2)
        assertTrue(game.build(1, 3, 3)); // Build at (3,3) to block path

        game.switchPlayer();
        assertTrue(game.moveWorker(1, 1, 1)); // Player 1's worker 2 moves to (2,2)
        assertTrue(game.build(1, 2, 1)); // Build at (2,1)

        game.switchPlayer();
        assertTrue(game.moveWorker(1, 3, 3));
        assertTrue(game.build(1, 2, 2)); // Player 2 builds at (2,2) to level 2

        game.switchPlayer();
        assertTrue(game.moveWorker(1, 1, 0));
        assertTrue(game.build(1, 2, 0)); // Player 1 builds at (2,2) to level 3

        game.switchPlayer();
        assertTrue(game.moveWorker(1, 3, 2));
        assertTrue(game.build(1, 2, 1));

        game.switchPlayer();
        assertTrue(game.moveWorker(1, 2, 0));
        assertTrue(game.build(1, 1, 0));

        game.switchPlayer();
        assertTrue(game.moveWorker(1, 3, 1));
        assertTrue(game.build(1, 2, 2));

        game.switchPlayer();
        assertTrue(game.moveWorker(1, 2, 1));
        assertTrue(game.build(1, 1, 1));

        game.switchPlayer();
        assertTrue(game.moveWorker(1, 3, 2));
        assertTrue(game.build(1, 4, 2));

        // Step 2: Player 1's Worker 2 moves to the top of the level-3 tower at (2,2)
        game.switchPlayer();
        assertTrue(game.moveWorker(1, 2, 2)); // Move to (2,2), level 3

        // Check victory condition (Player 1 should win)
        assertTrue(game.checkVictory()); // Player 1 wins by standing on level 3
    }

    @Test
    public void testGameSequence_Player2Turn() {
        // Player 1 moves and builds
        game.moveWorker(0, 1, 1);
        game.build(0, 1, 2);
        
        // Switch to Player 2
        game.switchPlayer();
        
        // Player 2 moves to (3,3) and builds at (3,4)
        assertTrue(game.moveWorker(0, 3, 3));
        assertTrue(game.build(0, 3, 4));
        
        // Switch back to Player 1
        game.switchPlayer();
        assertEquals(player1, game.getCurrentPlayer());
    }
}
