package com.rick.santorini;

public class Main {
    public static void main(String[] args) {
        // Create players
        Player player1 = new Player("Player A");
        Player player2 = new Player("Player B");

        // Initialize the game
        Game game = new Game(player1, player2);

        // Set initial positions for Player 1 and Player 2
        int[] player1Positions = {0, 0, 1, 1}; // Player 1's workers at (0,0) and (1,1)
        int[] player2Positions = {4, 4, 3, 3}; // Player 2's workers at (4,4) and (3,3)
        game.initPlayers(player1Positions, player2Positions);

        // Simulate a series of predefined game actions
        // Example action 1: Player A moves worker 0 to (0,1)
        if (game.moveWorker(0, 0, 1)) {
            System.out.println(game.getCurrentPlayer().getName() + " moves worker 0 to (0,1)");
            checkAndPrintGameStatus(game);
        }

        // Example action 2: Player A builds at (0,2)
        if (game.build(0, 0, 2)) {
            System.out.println(game.getCurrentPlayer().getName() + " builds at (0,2)");
            checkAndPrintGameStatus(game);
        }

        // Switch to Player B
        game.switchPlayer();

        // Example action 3: Player B moves worker 0 to (4,3)
        if (game.moveWorker(0, 4, 3)) {
            System.out.println(game.getCurrentPlayer().getName() + " moves worker 0 to (4,3)");
            checkAndPrintGameStatus(game);
        }

        // Example action 4: Player B builds at (4,2)
        if (game.build(0, 4, 2)) {
            System.out.println(game.getCurrentPlayer().getName() + " builds at (4,2)");
            checkAndPrintGameStatus(game);
        }

        // Switch back to Player A
        game.switchPlayer();

        // Continue the game with more moves and builds
        if (!game.isGameOver()) {
            if (game.moveWorker(1, 1, 2)) { // Player A's worker 1 moves to (1,2)
                System.out.println(game.getCurrentPlayer().getName() + " moves worker 1 to (1,2)");
                checkAndPrintGameStatus(game);
            }

            if (game.build(1, 2, 2)) { // Player A builds at (2,2)
                System.out.println(game.getCurrentPlayer().getName() + " builds at (2,2)");
                checkAndPrintGameStatus(game);
            }
        }

        // Example of checking for game over
        if (game.isGameOver()) {
            System.out.println("Game over! The winner is: " + game.getWinner().getName());
        } else {
            System.out.println("The game is still ongoing.");
        }
    }

        // Helper method to check and print game status
        private static void checkAndPrintGameStatus(Game game) {
        if (game.isGameOver()) {
            System.out.println("Game over! The winner is: " + game.getCurrentPlayer().getName());
            System.exit(0); // Exit the program if the game is over
        } else {
            System.out.println("No victory yet. The game continues.");
        }
    }
}
