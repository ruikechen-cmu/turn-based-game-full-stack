package com.rick.santorini;

public class Main {
    public static void main(String[] args) {
        // Create players
        Player player1 = new Player("Player A");
        Player player2 = new Player("Player B");

        // Initialize the game
        Game game = new Game(player1, player2);

        // Initialize players' workers
        player1.addWorker(new Worker(player1, 0, 0), 0);
        player1.addWorker(new Worker(player1, 1, 1), 1);
        player2.addWorker(new Worker(player2, 4, 4), 0);
        player2.addWorker(new Worker(player2, 3, 3), 1);

        // Simulate a series of predefined game actions
        // Example action 1: Player A moves worker 0 to (1,1)
        boolean moveSuccess = game.moveWorker(0, 1, 1);
        System.out.println("Player A move success: " + moveSuccess);

        // Example action 2: Player A builds at (1,2)
        boolean buildSuccess = game.build(0, 1, 2);
        System.out.println("Player A build success: " + buildSuccess);

        // Switch to Player B
        game.switchPlayer();

        // Example action 3: Player B moves worker 0 to (3,3)
        moveSuccess = game.moveWorker(0, 3, 3);
        System.out.println("Player B move success: " + moveSuccess);

        // Example action 4: Player B builds at (3,4)
        buildSuccess = game.build(0, 3, 4);
        System.out.println("Player B build success: " + buildSuccess);

        // Check for victory condition
        boolean victory = game.checkVictory();
        if (victory) {
            System.out.println(game.getCurrentPlayer().getName() + " wins!");
        } else {
            System.out.println("No victory yet.");
        }
    }
}
