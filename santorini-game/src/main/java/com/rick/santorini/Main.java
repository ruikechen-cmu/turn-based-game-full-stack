package com.rick.santorini;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Try-with-resources to automatically close the Scanner
        try (Scanner scanner = new Scanner(System.in)) {
            // Create player instances
            Player player1 = new Player("Player A");
            Player player2 = new Player("Player B");
            
            // Create a game instance with the players
            Game game = new Game(scanner);
            game.initPlayers(player1, player2);  // Pass players to the Game

            // Start the game
            game.play();
        }
    }
}
