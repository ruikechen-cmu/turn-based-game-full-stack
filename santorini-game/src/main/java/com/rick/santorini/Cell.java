package com.rick.santorini;

public class Cell {
    private Worker worker;
    private Tower tower; // Add a Tower to manage blocks and dome

    public Cell(int row, int col) {
        this.tower = new Tower(); // Initialize with an empty tower
    }

    // Get the worker on this cell
    public Worker getWorker() {
        return worker;
    }

    // Set a worker on this cell
    public void setWorker(Worker worker) {
        this.worker = worker;
    }

    // Remove the worker from this cell
    public void removeWorker() {
        this.worker = null;
    }

    // Get the tower height on this cell
    public int getTowerHeight() {
        return tower.getHeight();
    }

    // Build a block on this cell's tower
    public boolean buildBlock() {
        return tower.addBlock();
    }

    // Build a dome on this cell's tower
    public boolean buildDome() {
        return tower.addDome();
    }

    // Check if a dome can be built
    public boolean canBuildDome() {
        return tower.canAddDome();
    }

    // Check if the tower has a dome
    public boolean hasDome() {
        return tower.hasDome();
    }

    // Provide a string representation of the cell for debugging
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
