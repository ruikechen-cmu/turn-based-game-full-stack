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

    assertTrue(game.placeWorker(0, 0, 0));
    assertTrue(game.placeWorker(1, 1, 1));

    assertTrue(game.placeWorker(0, 4, 4));
    assertTrue(game.placeWorker(1, 3, 3));
    }

    @Test
public void testGameSequence_Player1WinsByReachingLevel3At_2_2() {
    // Step 1: Player 1's Worker 2 builds level 1 at (2,2)

    assertTrue(game.moveWorker(1, 1, 2)); // Move to (1,2)
    assertTrue(game.build(1, 2, 2)); // Build level 1 at (2,2)
    

    // Step 2: Player 2's Worker 2 builds level 2 at (2,2)
    assertTrue(game.moveWorker(1, 3, 2)); // Move to (3,2)
    assertTrue(game.build(1, 2, 2)); // Build level 1 at (2,2)
    

    // Step 3: Player 1's Worker 2 builds level 3 at (2,2)
    assertTrue(game.moveWorker(1, 1, 1)); // Move to (1,1)
    assertTrue(game.build(1, 2, 2)); // Build level 1 at (2,2)
    

    // Step 4: Player 2's Worker 2 builds level 1 at (2,1)
    assertTrue(game.moveWorker(1, 3, 1)); // Move to (3,1)
    assertTrue(game.build(1, 2, 1)); // Build level 1 at (2,1)
    

    // Step 5: Player 1's Worker 2 builds level 2 at (2,1)
    assertTrue(game.moveWorker(1, 1, 0)); // Move to (1,0)
    assertTrue(game.build(1, 2, 1)); // Build level 1 at (2,1)
    

    // Step 6: Player 2's Worker 2 builds level 1 at (2,0)
    assertTrue(game.moveWorker(1, 3, 0)); // Move to (3,0)
    assertTrue(game.build(1, 2, 0)); // Build level 1 at (2,0)
    

    // Step 7: Player 1's Worker 2 moves to (2,0)
    assertTrue(game.moveWorker(1, 2, 0)); // Move to (2,0)
    assertTrue(game.build(1, 1, 0)); // Build level 1 at (1,0)
    

    // Step 8: Player 2's Worker 2 builds level 1 at (3,0)
    assertTrue(game.moveWorker(1, 4, 0)); // Move to (4,0)
    assertTrue(game.build(1, 3, 0)); // Build level 1 at (3,0)
    

    // Step 10: Player 1's Worker 2 moves to (2,1)
    assertTrue(game.moveWorker(1, 2, 1)); // Move to (2,1)
    assertTrue(game.build(1, 1, 1)); // Build level 1 at (1,1)
    

    // Step 11: Player 2's Worker 2 builds level 3 at (3,1)
    assertTrue(game.moveWorker(1, 4, 1)); // Move to (4,1)
    assertTrue(game.build(1, 3, 1)); // Build level 1 at (3,1)
    

    // Step 12: Player 1's Worker 2 moves to (2,2)
    assertTrue(game.moveWorker(1, 2, 2)); // Move to (2,2)

    // Check victory condition (Player 1 should win)
    assertTrue(game.checkVictory()); // Player 1 wins by standing on level 3
}

    @Test
    public void testGameSequence_Player2Turn() {
        // Player 1 moves and builds
        assertTrue(game.moveWorker(0, 0, 1));
        assertTrue(game.build(0, 0, 2));
        
        // Switch to Player 2
        // Player 2 moves to (4,3) and builds at (3,4)
        assertTrue(game.moveWorker(0, 4, 3));
        assertTrue(game.build(0, 3, 4));
        
        // Switch back to Player 1
        assertEquals(player1, game.getCurrentPlayer());
    }

    @Test
    public void testGameSequence_CheckDome() {
        // Step 1: Player 1's Worker 2 builds level 1 at (2,2)
    
        assertTrue(game.moveWorker(1, 1, 2)); // Move to (1,2)
        assertTrue(game.build(1, 2, 2)); // Build level 1 at (2,2)
        
    
        // Step 2: Player 2's Worker 2 builds level 2 at (2,2)
        assertTrue(game.moveWorker(1, 3, 2)); // Move to (3,2)
        assertTrue(game.build(1, 2, 2)); // Build level 1 at (2,2)
        
    
        // Step 3: Player 1's Worker 2 builds level 3 at (2,2)
        assertTrue(game.moveWorker(1, 1, 1)); // Move to (1,1)
        assertTrue(game.build(1, 2, 2)); // Build level 1 at (2,2)
        
    
        // Step 4: Player 2's Worker 2 builds level 1 at (2,1)
        assertTrue(game.moveWorker(1, 3, 3)); // Move to (3,1)
        assertTrue(game.build(1, 2, 2)); // Build level 1 at (2,1)
        
        Cell targetCell = game.getGrid().getCell(2, 2);
        assertTrue(targetCell.hasDome(), "Cell should have a dome after building dome.");
        assertEquals("DOME", targetCell.getState(), "Cell state should be DOME after building dome.");
    }
}
