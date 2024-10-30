/**
 * The Cell class represents a single cell in the grid of the Santorini game.
 * Each cell can contain a worker and a tower that is composed of blocks and/or a dome.
 */
package com.rick.santorini;

public class Cell {
    private Worker worker;
    private Tower tower;

    /**
     * Constructs a new Cell with an empty tower.
     *
     * @param row The row position of the cell in the grid.
     * @param col The column position of the cell in the grid.
     */
    public Cell(int row, int col) {
        this.tower = new Tower();
    }

    /**
     * Gets the worker on this cell.
     *
     * @return The worker occupying this cell, or null if the cell is unoccupied.
     */
    public Worker getWorker() {
        return worker;
    }

    /**
     * Sets a worker on this cell.
     *
     * @param worker The worker to be placed on this cell.
     */
    public void setWorker(Worker worker) {
        this.worker = worker;
    }

    /**
     * Removes the worker from this cell.
     */
    public void removeWorker() {
        this.worker = null;
    }

    /**
     * Gets the current tower height of this cell.
     *
     * @return The height of the tower in terms of the number of blocks.
     */
    public int getTowerHeight() {
        return tower.getHeight();
    }

    /**
     * Builds a block on this cell's tower.
     *
     * @return true if the block is successfully added; false if the tower is already at maximum height.
     */
    public boolean buildBlock() {
        return tower.addBlock();
    }

    /**
     * Builds a dome on this cell's tower.
     *
     * @return true if the dome is successfully added; false if the dome cannot be added.
     */
    public boolean buildDome() {
        return tower.addDome();
    }

    /**
     * Checks if a dome can be built on this cell's tower.
     *
     * @return true if a dome can be added; false otherwise.
     */
    public boolean canBuildDome() {
        return tower.canAddDome();
    }

    /**
     * Checks if the tower on this cell has a dome.
     *
     * @return true if the tower has a dome; false otherwise.
     */
    public boolean hasDome() {
        return tower.hasDome();
    }

    /**
     * Provides a string representation of the cell for debugging purposes.
     *
     * @return A string representation of the cell's state, including tower and worker information.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cell with ").append(tower);
        if (worker != null) {
            sb.append(", occupied by worker");
        }
        return sb.toString();
    }
}
