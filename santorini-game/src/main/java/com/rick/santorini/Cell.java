package com.rick.santorini;

/**
 * The Cell class represents a single cell in the Santorini game grid.
 * It manages the state of the tower and whether the cell is occupied by a worker.
 */
public class Cell {
    private Tower tower; // The tower associated with this cell
    private boolean isOccupied; // Indicates if the cell is occupied by a worker

    /**
     * Constructs a new Cell with an empty tower and no worker.
     *
     * @param row The row position of the cell in the grid.
     * @param col The column position of the cell in the grid.
     */
    public Cell(int row, int col) {
        this.tower = new Tower(); // Initialize with an empty tower
        this.isOccupied = false; // Initially unoccupied
    }

    /**
     * Checks if the cell is occupied by a worker.
     *
     * @return true if the cell is occupied; false otherwise.
     */
    public boolean isOccupied() {
        return isOccupied;
    }

    /**
     * Sets the occupied status of the cell.
     *
     * @param occupied true if a worker is present; false otherwise.
     */
    public void setOccupied(boolean occupied) {
        this.isOccupied = occupied;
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
     * Builds a block on the tower in this cell, if possible.
     *
     * @return true if the block is successfully added; false if the tower is at maximum height.
     */
    public boolean buildBlock() {
        return tower.addBlock();
    }

    /**
     * Builds a dome on the tower in this cell, if possible.
     *
     * @return true if the dome is successfully added; false otherwise.
     */
    public boolean buildDome() {
        return tower.addDome();
    }

    /**
     * Checks if a dome can be built on the tower in this cell.
     *
     * @return true if a dome can be added; false otherwise.
     */
    public boolean canBuildDome() {
        return tower.canAddDome();
    }

    /**
     * Checks if the tower in this cell has a dome.
     *
     * @return true if the tower has a dome; false otherwise.
     */
    public boolean hasDome() {
        return tower.hasDome();
    }

    /**
     * Provides a string representation of the cell for debugging purposes.
     *
     * @return A string representation of the cell's state, including tower and occupation status.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Cell with ").append(tower);
        if (isOccupied) {
            sb.append(", occupied by a worker");
        } else {
            sb.append(", unoccupied");
        }
        return sb.toString();
    }
}
