/**
 * The Player class represents a player in the Santorini game.
 * Each player has a name and manages two workers for the game.
 */
package com.rick.santorini;

public class Player {
    private String name;
    private Worker[] workers;

    /**
     * Constructs a new Player with a given name and initializes two workers.
     *
     * @param name The name of the player.
     */
    public Player(String name) {
        this.name = name;
        workers = new Worker[2];
    }

    /**
     * Gets the name of the player.
     *
     * @return The player's name.
     */
    public String getName() {
        return name;
    }

    /**
     * Adds a worker to the player's set of workers.
     *
     * @param worker The worker to be added.
     * @param index The index (0 or 1) to specify which worker to add.
     */
    public void addWorker(Worker worker, int index) {
        worker = new Worker(this, index, worker.getRow(), worker.getCol()); 
        workers[index] = worker;
    }

    /**
     * Gets the array of the player's workers.
     *
     * @return An array of Worker objects representing the player's workers.
     */
    public Worker[] getWorkers() {
        return workers;
    }
}
