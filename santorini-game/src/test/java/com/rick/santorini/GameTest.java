package com.rick.santorini;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

public class GameTest {
    private Game game;
    private Player player1;
    private Player player2;

    @BeforeEach
    public void setUp() {
        player1 = new Player("Player A");
        player2 = new Player("Player B");
        game = new Game(new Scanner(System.in));
        game.initPlayers(player1, player2);  // Ensure players are initialized with workers
    }

    @Test
    public void testWorkerMove() {
        Worker worker = player1.getWorkers()[0];
        worker.setPosition(0, 0);  // Set initial position
        game.getGrid().moveWorker(worker, 0, 1);  // Move worker to (0, 1)

        assertEquals(0, worker.getRow());
        assertEquals(1, worker.getCol());
        assertNotNull(game.getGrid().getCell(0, 1).getWorker());  // Check worker is in new position
    }

    @Test
    public void testBuildTower() {
        Worker worker = player1.getWorkers()[0];
        worker.setPosition(0, 0);
        game.getGrid().moveWorker(worker, 0, 1);  // Move to (0, 1)

        game.getGrid().build(worker, 0, 2);  // Build a tower at (0, 2)

        assertEquals(1, game.getGrid().getCell(0, 2).getTowerHeight());  // Check tower height
    }

    @Test
    public void testWinCondition() {
        Worker worker = player1.getWorkers()[0];
        worker.setPosition(0, 0);
        game.getGrid().moveWorker(worker, 0, 1);  // Move to (0, 1)
        game.getGrid().build(worker, 0, 2);  // Build at (0, 2)
        game.getGrid().build(worker, 0, 2);  // Build again at (0, 2)
        game.getGrid().build(worker, 0, 2);  // Build third time at (0, 2)

        // Now move to (0, 2), expecting to win
        game.getGrid().moveWorker(worker, 0, 2);
        assertTrue(game.checkVictory(worker));  // Check if player has won
    }

    // Additional tests can be added to cover other functionalities
}
