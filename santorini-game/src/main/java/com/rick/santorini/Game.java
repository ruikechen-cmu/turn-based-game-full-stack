package com.rick.santorini;

public class Game {
    private Grid grid;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private boolean isGameOver;
    private Player winner;

    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;  // Start with player 1
        this.grid = new Grid();
        this.isGameOver = false;
        this.winner = null;
    }

    // Set initial positions for players' workers
    public void initPlayers(int[] player1Positions, int[] player2Positions) {
        setInitialWorkerPosition(player1, 0, player1Positions[0], player1Positions[1]);
        setInitialWorkerPosition(player1, 1, player1Positions[2], player1Positions[3]);

        setInitialWorkerPosition(player2, 0, player2Positions[0], player2Positions[1]);
        setInitialWorkerPosition(player2, 1, player2Positions[2], player2Positions[3]);
    }

    // Set initial worker position
    private void setInitialWorkerPosition(Player player, int workerIndex, int row, int col) {
        Worker worker = new Worker(player, row, col);
        player.addWorker(worker, workerIndex);
        grid.getCell(row, col).setWorker(worker); // Place worker on the grid
    }

    // Attempt to move a worker
    public boolean moveWorker(int workerIndex, int newRow, int newCol) {
        if (isGameOver) return false; // Game already ended

        Worker worker = currentPlayer.getWorkers()[workerIndex];
        if (grid.isValidMove(currentPlayer, worker, newRow, newCol)) {
            grid.moveWorker(currentPlayer, worker, newRow, newCol);

            // Check victory after moving
            if (checkVictory()) {
                endGame(); // End the game if victory is achieved
            }
            return true;
        }
        return false;
    }

    // Attempt to build
    public boolean build(int workerIndex, int buildRow, int buildCol) {
        if (isGameOver) return false; // Game already ended

        Worker worker = currentPlayer.getWorkers()[workerIndex];
        if (grid.isValidBuild(currentPlayer, worker, buildRow, buildCol)) {
            grid.build(currentPlayer, worker, buildRow, buildCol);
            return true;
        }
        return false;
    }

    // Switch current player
    public void switchPlayer() {
        if (!isGameOver) {
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
        }
    }

    // Check if the current player has won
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

    // End the game and set the winner to the current player
    private void endGame() {
        this.isGameOver = true;
        this.winner = currentPlayer; // Set the winner to the current player
    }

    // Check if the game is over
    public boolean isGameOver() {
        return isGameOver;
    }

    // Get the winner
    public Player getWinner() {
        return winner;
    }

    // Get the current player
    public Player getCurrentPlayer() {
        return currentPlayer;
    }
}
