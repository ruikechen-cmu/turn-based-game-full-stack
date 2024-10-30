package com.rick.santorini;

public class Grid {
    private Cell[][] cells;

    public Grid() {
        cells = new Cell[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                cells[i][j] = new Cell(i, j);
            }
        }
    }

    public void moveWorker(Player currentPlayer, Worker worker, int newRow, int newCol) {
        // Ensure the worker belongs to the current player
        if (!worker.getPlayer().equals(currentPlayer)) {
            System.out.println("You cannot move this worker. It doesn't belong to you.");
            return;
        }

        // Validate the move
        if (!isValidMove(currentPlayer, worker, newRow, newCol)) {
            System.out.println("Invalid move. Target cell is occupied, too far, or height difference is too high.");
            return;
        }

        // Move the worker if valid
        cells[worker.getRow()][worker.getCol()].removeWorker();
        worker.setPosition(newRow, newCol);
        cells[newRow][newCol].setWorker(worker);
    }

    public void build(Player currentPlayer, Worker worker, int row, int col) {
        // Ensure the worker belongs to the current player
        if (!worker.getPlayer().equals(currentPlayer)) {
            System.out.println("You cannot build with this worker. It doesn't belong to you.");
            return;
        }

        // Validate the build action
        if (!isValidBuild(currentPlayer, worker, row, col)) {
            System.out.println("Invalid build. Target cell is occupied, too far, or already has a dome.");
            return;
        }

        // Build a block or a dome if valid
        Cell targetCell = cells[row][col];
        if (targetCell.getTowerHeight() == 3) {
            if (targetCell.canBuildDome()) {
                targetCell.buildDome();
                System.out.println("Dome built successfully!");
            } else {
                System.out.println("Cannot build a dome here!");
            }
        } else {
            targetCell.buildBlock();
            System.out.println("Block built successfully!");
        }
    }

    // Check if a move is valid
    public boolean isValidMove(Player currentPlayer, Worker worker, int newRow, int newCol) {
        
        int currentRow = worker.getRow();
        int currentCol = worker.getCol();

        // Ensure the worker belongs to the current player
        if (!worker.getPlayer().equals(currentPlayer)) {
            return false;
        }

        // Check if the move is to an adjacent cell
        if (Math.abs(newRow - currentRow) > 1 || Math.abs(newCol - currentCol) > 1) {
            return false;
        }

        // Check if the target cell is occupied
        if (cells[newRow][newCol].getWorker() != null) {
            return false;
        }

        // Check if the target cell has a dome
        if (cells[newRow][newCol].hasDome()) {
            return false; 
        }

        // Check if the height difference is greater than 1
        if (cells[newRow][newCol].getTowerHeight() - cells[currentRow][currentCol].getTowerHeight() > 1) {
            return false;
        }

        return true;
    }

    // Check if building a block is valid
    public boolean isValidBuild(Player currentPlayer, Worker worker, int buildRow, int buildCol) {
        int currentRow = worker.getRow();
        int currentCol = worker.getCol();

        // Active player/action check: Ensure the worker belongs to the current player
        if (!worker.getPlayer().equals(currentPlayer)) {
            return false;
        }

        // Check if the build is in the same cell as the worker
        if (buildRow == currentRow && buildCol == currentCol) {
            return false;  // Cannot build in the same cell as the worker
        }

        // Distance check: Ensure the target cell is within one step of the worker's current position
        if (Math.abs(buildRow - currentRow) > 1 || Math.abs(buildCol - currentCol) > 1) {
            return false;
        }

        // Occupied check: Ensure the target cell is not occupied by a worker or a dome
        Cell targetCell = cells[buildRow][buildCol];
        if (targetCell.getWorker() != null || targetCell.hasDome()) {
            return false;
        }

        // Check if the tower height exceeds level 3 (i.e., already has a dome)
        if (targetCell.getTowerHeight() >= 4) {
            return false;
        }

        return true;
    }


    public Cell getCell(int row, int col) {
        return cells[row][col];
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                if (cells[i][j].getWorker() != null) {
                    sb.append("P ");  // Indicate player worker
                } else if (cells[i][j].getTowerHeight() > 0) {
                    sb.append(cells[i][j].getTowerHeight() + " ");  // Indicate tower height
                } else {
                    sb.append("0 ");  // Indicate empty cell
                }
            }
            sb.append("\n");
        }
        return sb.toString();
    }
}
