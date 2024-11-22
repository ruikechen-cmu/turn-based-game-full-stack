package com.rick.santorini;

/**
 * The Cell class represents a single cell in the Santorini game grid.
 * It manages the state of the tower and whether the cell is occupied by a worker.
 */
public class Cell {
    private Tower tower; // The tower associated with this cell
    private boolean isOccupied; // Indicates if the cell is occupied by a worker
    private Worker worker;
    private int row;
    private int col;

    /**
     * Constructs a new Cell with an empty tower and no worker.
     *
     * @param row The row position of the cell in the grid.
     * @param col The column position of the cell in the grid.
     */
    public Cell() {
        this.tower = new Tower(); // Initialize with an empty tower
        this.isOccupied = false; // Initially unoccupied
        this.worker=null;
    }

    public Cell(int row, int col, String state, int height) {
        this.row = row;
        this.col = col;
        this.tower = new Tower();
        for (int i = 0; i < height; i++) {
            this.tower.addBlock(); // Build the tower to the specified height
        }
        if ("DOME".equals(state)) {
            this.tower.addDome();
        }
        this.isOccupied = "WORKER_A".equals(state) || "WORKER_B".equals(state);
        this.worker = null; // You can set a specific worker if needed later
    }


    /**
     * Gets the row position of the cell.
     *
     * @return The row position of the cell.
     */
    public int getRow() {
        return row;
    }

    /**
     * Gets the column position of the cell.
     *
     * @return The column position of the cell.
     */
    public int getCol() {
        return col;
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
        if (!occupied) {
            this.worker = null;
        }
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
     * Sets the worker occupying this cell.
     *
     * @param worker The worker to occupy this cell.
     */
    public void setWorker(Worker worker) {
        this.worker = worker;
        this.isOccupied = (worker != null); // Update occupation status
    }

    /**
     * Gets the worker occupying this cell, if any.
     *
     * @return The worker in this cell, or null if unoccupied.
     */
    public Worker getWorker() {
        return worker;
    }

    /**
     * Returns the state of the cell in the format required by the GameState for the frontend.
     *
     * @return A string representing the cell state ("EMPTY", "WORKER_A", "WORKER_B", "TOWER", "DOME").
     */
    public String getState() {
        if (hasDome()) {
            return "DOME";
        } else if (isOccupied) {
            if (worker != null && worker.getPlayer() != null) {
                String playerState = worker.getPlayer().getName().equals("Player 1") ? "WORKER_A" : "WORKER_B";
                return playerState + "_" + worker.getIndex(); // 显示玩家和工人索引
            }
            return "EMPTY";
        } else if (getTowerHeight() > 0) {
            return "TOWER";
        } else {
            return "EMPTY";
        }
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
