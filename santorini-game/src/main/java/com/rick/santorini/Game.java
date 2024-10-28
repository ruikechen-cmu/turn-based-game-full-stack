package com.rick.santorini;

public class Game {
    private Grid grid;
    private Player player1;
    private Player player2;
    private Player currentPlayer;

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;  // Start with player 1
        this.grid = new Grid();
    }

    // Initialize players' workers
    public void initPlayers() {
        player1.addWorker(new Worker(player1, 0, 0), 0);
        player1.addWorker(new Worker(player1, 1, 1), 1);
        player2.addWorker(new Worker(player2, 4, 4), 0);
        player2.addWorker(new Worker(player2, 3, 3), 1);
    }

    // Attempt to move a worker
    public boolean moveWorker(int workerIndex, int newRow, int newCol) {
        Worker worker = currentPlayer.getWorkers()[workerIndex];
        if (grid.isValidMove(currentPlayer, worker, newRow, newCol)) {
            grid.moveWorker(currentPlayer, worker, newRow, newCol);
            return true;
        }
        return false;
    }

    // Attempt to build
    public boolean build(int workerIndex, int buildRow, int buildCol) {
        Worker worker = currentPlayer.getWorkers()[workerIndex];
        if (grid.isValidBuild(currentPlayer, worker, buildRow, buildCol)) {
            grid.build(currentPlayer, worker, buildRow, buildCol);
            return true;
        }
        return false;
    }

    // Switch current player
    public void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public Grid getGrid() {
        return grid;
    }

    public boolean checkVictory() {
        for (Worker worker : currentPlayer.getWorkers()) {
            int row = worker.getRow();
            int col = worker.getCol();
            if (grid.getCell(row, col).getTowerHeight() == 3) {
                return true; // Victory condition met
            }
        }
        return false; // No worker is on the third level
    }
}
