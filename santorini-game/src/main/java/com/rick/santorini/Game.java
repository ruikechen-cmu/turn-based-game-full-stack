/**
 * The Game class manages the overall logic of the Santorini game,
 * including player turns, worker movements, building actions, and victory conditions.
 */
package com.rick.santorini;

public class Game {
    private Grid grid;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private boolean isGameOver;
    private Player winner;
    private String currentAction;

    /**
     * Constructs a new Game instance with two players and initializes the grid.
     * The game starts with Player 1 as the current player.
     *
     * @param player1 The first player.
     * @param player2 The second player.
     */
    public Game(Player player1, Player player2) {
        this.player1 = player1;
        this.player2 = player2;
        this.currentPlayer = player1;
        this.grid = new Grid();
        this.isGameOver = false;
        this.winner = null;
        this.currentAction = "move";
    }

    /**
     * Sets the initial positions of players' workers on the grid.
     *
     * @param player1Positions An array of coordinates for Player 1's workers.
     *        The first two elements represent the coordinates (row, col) of the first worker,
     *        and the next two elements represent the coordinates of the second worker.
     * @param player2Positions An array of coordinates for Player 2's workers.
     *        The first two elements represent the coordinates (row, col) of the first worker,
     *        and the next two elements represent the coordinates of the second worker.
     */
    public void initPlayers(int[] player1Positions, int[] player2Positions) {
        setInitialWorkerPosition(player1, 0, player1Positions[0], player1Positions[1]);
        setInitialWorkerPosition(player1, 1, player1Positions[2], player1Positions[3]);
        setInitialWorkerPosition(player2, 0, player2Positions[0], player2Positions[1]);
        setInitialWorkerPosition(player2, 1, player2Positions[2], player2Positions[3]);
    }

    /**
     * Sets the initial position of a worker on the grid.
     *
     * @param player The player to which the worker belongs.
     * @param workerIndex The index of the worker (0 or 1).
     * @param row The row position of the worker.
     * @param col The column position of the worker.
     */
    private void setInitialWorkerPosition(Player player, int workerIndex, int row, int col) {
        Worker worker = new Worker(player, row, col);
        player.addWorker(worker, workerIndex);
        grid.getCell(row, col).setOccupied(true);
    }

    private boolean isCurrentAction(String action) {
        return currentAction.equals(action);
    }
    

    /**
     * Attempts to move the specified worker of the current player to a new position.
     *
     * @param workerIndex The index of the worker to move (0 or 1).
     * @param newRow The new row position of the worker.
     * @param newCol The new column position of the worker.
     * @return true if the move is valid and successful; false otherwise.
     */
    public boolean moveWorker(int workerIndex, int newRow, int newCol) {
        if (isGameOver) return false;

        if (!isCurrentAction("move")) {
            System.out.println("Invalid action: You must move before building!");
            return false;
        }

        Worker worker = currentPlayer.getWorkers()[workerIndex];
        if (grid.isValidMove(currentPlayer, worker, newRow, newCol)) {
            grid.moveWorker(currentPlayer, worker, newRow, newCol);

            // After a successful move, switch to the "build" action
        currentAction = "build";

            // Check victory condition after moving
            if (checkVictory()) {
                endGame();
            }
            return true;
        }
        return false;
    }

    /**
     * Attempts to build a block or dome at the specified location for the current player's worker.
     *
     * @param workerIndex The index of the worker performing the build (0 or 1).
     * @param buildRow The row of the target build location.
     * @param buildCol The column of the target build location.
     * @return true if the build is valid and successful; false otherwise.
     */
    public boolean build(int workerIndex, int buildRow, int buildCol) {
        if (isGameOver) return false;

        if (!isCurrentAction("build")) {
            System.out.println("Invalid action: You must build after moving!");
            return false;
        }

        Worker worker = currentPlayer.getWorkers()[workerIndex];
        if (grid.isValidBuild(currentPlayer, worker, buildRow, buildCol)) {
            grid.build(currentPlayer, worker, buildRow, buildCol);

            // After a successful build, reset the action for the next player
        currentAction = "none"; // Prevent further actions until the next turn

            return true;
        }
        return false;
    }

    /**
     * Switches the turn to the next player if the game is not over.
     */
    public void switchPlayer() {
        if (!isGameOver) {
            currentPlayer = (currentPlayer == player1) ? player2 : player1;
            currentAction = "move"; // New turn starts with "move"
        }
    }

    /**
     * Checks if the current player has won by moving to the third level of a tower.
     *
     * @return true if the current player has won; false otherwise.
     */
    public boolean checkVictory() {
        for (Worker worker : currentPlayer.getWorkers()) {
            int row = worker.getRow();
            int col = worker.getCol();
            if (grid.getCell(row, col).getTowerHeight() == 3) {
                return true;
            }
        }
        return false;
    }

    /**
     * Ends the game and sets the winner to the current player.
     */
    private void endGame() {
        this.isGameOver = true;
        this.winner = currentPlayer;
    }

    /**
     * Checks if the game is over.
     *
     * @return true if the game is over; false otherwise.
     */
    public boolean isGameOver() {
        return isGameOver;
    }

    /**
     * Gets the winner of the game.
     *
     * @return The winning player if the game is over; null otherwise.
     */
    public Player getWinner() {
        return winner;
    }

    /**
     * Gets the current player.
     *
     * @return The current player.
     */
    public Player getCurrentPlayer() {
        return currentPlayer;
    }

    public void runTurn(int workerIndex, int newRow, int newCol, int buildRow, int buildCol) {
        // Move the worker
        moveWorker(workerIndex, newRow, newCol);

        // Build a structure
        build(workerIndex, buildRow, buildCol);

        // Check for win condition
        if (checkVictory()) {
            System.out.println("Game over! Player " + getCurrentPlayer().getName() + " wins!");
            return;
        }

        // Switch to the next player
        switchPlayer();
    }


    public Grid getGrid() {
        return grid;
    }

    public GameState getGameState() {
        return new GameState(grid, currentPlayer, currentAction, isGameOver, winner);
    }
    
}
