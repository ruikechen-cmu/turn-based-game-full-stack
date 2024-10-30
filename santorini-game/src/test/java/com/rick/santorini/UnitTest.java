package com.rick.santorini;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class UnitTest {
    private Grid grid;
    private Player player;
    private Worker worker1;
    private Worker worker2;

    @BeforeEach
    public void setup() {
        grid = new Grid();
        player = new Player("Player A");
        worker1 = new Worker(player, 0, 0);
        worker2 = new Worker(player, 1, 1);

        // Place worker1 and worker2 on the grid
        grid.getCell(0, 0).setWorker(worker1);
        grid.getCell(1, 1).setWorker(worker2);
    }

    @Test
    public void testIsValidMove_CannotMoveToOccupiedCell() {
        // Worker1 tries to move to a cell occupied by Worker2
        assertFalse(grid.isValidMove(player, worker1, 1, 1), 
                    "Worker should not be able to move to a cell occupied by another worker");
    }

    @Test
    public void testIsValidMove_ValidAdjacentMove() {
        // Worker1 moves to an adjacent unoccupied cell
        assertTrue(grid.isValidMove(player, worker1, 0, 1), 
                   "Worker should be able to move to an adjacent unoccupied cell");
    }

    @Test
    public void testIsValidMove_InvalidMove_NotAdjacent() {
        // Worker1 tries to move to a non-adjacent cell
        assertFalse(grid.isValidMove(player, worker1, 2, 2), 
                    "Worker should not be able to move to a non-adjacent cell");
    }

    @Test
    public void testIsValidMove_InvalidMove_TooHigh() {
        // Target cell is two levels higher than the current cell
        grid.getCell(0, 1).buildBlock();
        grid.getCell(0, 1).buildBlock();  // Now at level 2
        assertFalse(grid.isValidMove(player, worker1, 0, 1), 
                    "Worker should not be able to move to a cell more than one level higher");
    }

    @Test
    public void testIsValidMove_ValidClimb() {
        // Target cell is one level higher, valid climb
        grid.getCell(0, 1).buildBlock();  // Now at level 1
        assertTrue(grid.isValidMove(player, worker1, 0, 1), 
                   "Worker should be able to move to a cell one level higher");
    }

    @Test
    public void testIsValidMove_CannotMoveToDome() {
        // Target cell has a dome
        grid.getCell(0, 1).buildBlock();
        grid.getCell(0, 1).buildBlock();
        grid.getCell(0, 1).buildBlock();
        grid.getCell(0, 1).buildDome();  // Dome on level 3
        assertFalse(grid.isValidMove(player, worker1, 0, 1), 
                    "Worker should not be able to move to a cell with a dome");
    }

    @Test
    public void testIsValidBuild_ValidAdjacentBuild() {
        // Worker1 builds in an adjacent unoccupied cell
        worker1.setPosition(0, 0);
        assertTrue(grid.isValidBuild(player, worker1, 0, 1), 
                   "Worker should be able to build in an adjacent unoccupied cell");
    }

    @Test
    public void testIsValidBuild_CannotBuildInSameCell() {
        // Worker1 tries to build in its own cell
        worker1.setPosition(0, 0);
        assertFalse(grid.isValidBuild(player, worker1, 0, 0), 
                    "Worker should not be able to build in its own cell");
    }

    @Test
    public void testIsValidBuild_CannotBuildOnOccupiedCell() {
        // Worker1 tries to build in a cell occupied by Worker2
        worker1.setPosition(0, 0);
        assertFalse(grid.isValidBuild(player, worker1, 1, 1), 
                    "Worker should not be able to build in a cell occupied by another worker");
    }

    @Test
    public void testIsValidBuild_CannotBuildOnDome() {
        // Worker1 tries to build on a cell with a dome
        worker1.setPosition(0, 0);
        grid.getCell(0, 1).buildBlock();
        grid.getCell(0, 1).buildBlock();
        grid.getCell(0, 1).buildBlock();
        grid.getCell(0, 1).buildDome();  // Dome on level 3
        assertFalse(grid.isValidBuild(player, worker1, 0, 1), 
                    "Worker should not be able to build on a cell with a dome");
    }

    @Test
    public void testIsValidBuild_ValidBuildToLevel3() {
        // Worker1 builds up to level 3 in an adjacent cell
        worker1.setPosition(0, 0);
        grid.getCell(0, 1).buildBlock();  // Level 1
        grid.getCell(0, 1).buildBlock();  // Level 2
        assertTrue(grid.isValidBuild(player, worker1, 0, 1), 
                   "Worker should be able to build to level 3 in an adjacent cell");
    }
}
