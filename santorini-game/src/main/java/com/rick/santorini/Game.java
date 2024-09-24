package com.rick.santorini;

import java.util.Scanner;

public class Game {
    private Grid grid;
    private Player player1;
    private Player player2;
    private Player currentPlayer;
    private Scanner scanner;

    public Game(Scanner scanner) {
        this.scanner = scanner;
        grid = new Grid();
    }

    public void initPlayers(Player p1, Player p2) {
        this.player1 = p1;
        this.player2 = p2;

        // Initialize workers for each player
        player1.addWorker(new Worker(player1, 0, 0), 0);
        player1.addWorker(new Worker(player1, 1, 1), 1);
        player2.addWorker(new Worker(player2, 4, 4), 0);
        player2.addWorker(new Worker(player2, 3, 3), 1);

        currentPlayer = player1;  // Set current player to Player A
    }

    public void play() {
        initGame();  // Initialize game logic
    
        while (true) {
            System.out.println(grid);  // Output current grid state
            System.out.println(currentPlayer.getName() + "'s turn");
    
            // Choose worker
            System.out.println("Choose worker 1 or 2 (or -1 to exit):");
            int workerChoice = scanner.nextInt();
            if (workerChoice == -1) {
                System.out.println("Game over!");
                break;
            }
    
            Worker worker = currentPlayer.getWorkers()[workerChoice - 1];
    
            // Move the worker
            int newRow = getInputInRange("Enter new row:", 0, 4);
            int newCol = getInputInRange("Enter new column:", 0, 4);
    
            // Validate the move before executing
            if (!grid.isValidMove(worker, newRow, newCol)) {
                System.out.println("Invalid move. Target cell is occupied or move is not valid.");
                continue;  // Skip to the next iteration
            }
    
            grid.moveWorker(worker, newRow, newCol);  // Move worker if valid
    
            // Build a tower
            int buildRow = getInputInRange("Choose where to build (row):", 0, 4);
            int buildCol = getInputInRange("Choose where to build (column):", 0, 4);
            if (grid.isValidBuild(worker, buildRow, buildCol)) {
                grid.build(worker, buildRow, buildCol);  // Build if valid
            } else {
                System.out.println("Invalid build. Try again.");
                continue;  // Skip to the next iteration
            }
    
            // Check victory condition
            if (checkVictory(worker)) {
                System.out.println(currentPlayer.getName() + " wins the game!");
                break;
            }
    
            // Switch player
            switchPlayer();
        }
    }
    

    // Method to ensure user input is within valid range
    private int getInputInRange(String prompt, int min, int max) {
        int input;
        while (true) {
            System.out.println(prompt);
            input = scanner.nextInt();
            if (input >= min && input <= max) {
                break;
            } else {
                System.out.println("Invalid input. Please enter a number between " + min + " and " + max + ".");
            }
        }
        return input;
    }

    // Check if a player has met the victory condition
    public boolean checkVictory(Worker worker) {
        Cell workerCell = grid.getCell(worker.getRow(), worker.getCol());
        return workerCell.getTowerHeight() == 3;  // Check if on top of level-3 tower
    }

    // Switch current player
    public void switchPlayer() {
        currentPlayer = (currentPlayer == player1) ? player2 : player1;
    }

    // Initialize game logic (optional)
    private void initGame() {
        // Display initial positions of workers if needed
        System.out.println("Initial positions of workers:");
        System.out.println(player1.getName() + " Worker 1: (0, 0)");
        System.out.println(player1.getName() + " Worker 2: (1, 1)");
        System.out.println(player2.getName() + " Worker 1: (4, 4)");
        System.out.println(player2.getName() + " Worker 2: (3, 3)");
    }

    public Grid getGrid() {
        return grid;
    }

    public Player getCurrentPlayer() {
        return currentPlayer;
    }
}
