package com.rick.santorini;

public class Cell {
    private Worker worker;
    private int towerHeight;
    private boolean hasDome;  // Track if a dome is present

    public Cell(int row, int col) {
        this.towerHeight = 0;
        this.hasDome = false;  // Initialize dome presence
    }

    public Worker getWorker() {
        return worker;
    }

    public void setWorker(Worker worker) {
        this.worker = worker;
    }

    public void removeWorker() {
        this.worker = null;
    }

    public int getTowerHeight() {
        return towerHeight;
    }

    public void build() {
        if (towerHeight < 3) {
            towerHeight++;  // Increase tower height
        } else {
            System.out.println("A dome is built on top of the tower!");
        }
    }

    // Method to build a dome on a level-3 tower
    public void buildDome() {
        if (towerHeight == 3 && !hasDome) {
            hasDome = true;  // Mark dome as built
        } else {
            System.out.println("Cannot build a dome here!");
        }
    }

    // Check if a dome can be built
    public boolean canBuildDome() {
        return towerHeight == 3 && !hasDome;  // Valid if tower is level 3 and no dome exists
    }

    // Add hasDome method to check if a dome is present
    public boolean hasDome() {
        return hasDome;
    }
}
