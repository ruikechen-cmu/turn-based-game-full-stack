/**
 * The Worker class represents a worker piece in the Santorini game.
 * Each worker has a position on the grid and belongs to a player.
 */
package com.rick.santorini;

public class Worker {
    private int row;
    private int col;
    private Player player;
    private int index;

    /**
     * Constructs a new Worker with a specified player and initial position.
     *
     * @param player The player to whom this worker belongs.
     * @param row The initial row position of the worker.
     * @param col The initial column position of the worker.
     */
    public Worker(Player player, int index, int row, int col) {
        this.player = player;
        this.row = row;
        this.col = col;
        this.index = index;
    }

    public int getIndex(){
        return index;
    }

    /**
     * Gets the player who owns this worker.
     *
     * @return The player who owns this worker.
     */
    public Player getPlayer() {
        return player;
    }

    /**
     * Gets the current row position of the worker.
     *
     * @return The current row of the worker.
     */
    public int getRow() {
        return row;
    }

    /**
     * Gets the current column position of the worker.
     *
     * @return The current column of the worker.
     */
    public int getCol() {
        return col;
    }

    /**
     * Sets the new position of the worker on the grid.
     *
     * @param row The new row position of the worker.
     * @param col The new column position of the worker.
     */
    public void setPosition(int row, int col) {
        this.row = row;
        this.col = col;
    }
}
