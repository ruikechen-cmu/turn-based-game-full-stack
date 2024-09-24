package com.rick.santorini;

public class Player {
    private String name;
    private Worker[] workers;

    public Player(String name) {
        this.name = name;
        workers = new Worker[2];  // Initialize array for 2 workers
    }

    public String getName() {
        return name;
    }

    public void addWorker(Worker worker, int index) {
        workers[index] = worker;  // Add worker to the array
    }

    public Worker[] getWorkers() {
        return workers;
    }
}
