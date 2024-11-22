/**
 * The Grid class represents the 5x5 game board for the Santorini game.
 * It manages the movement and building actions for workers and tracks the state of cells.
 */
package com.rick.santorini;

public class Grid {
    private Cell[][] cells;

    /**
     * Constructs a new 5x5 Grid with empty cells.
     */
    public Grid() {
        cells = new Cell[5][5];
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                cells[i][j] = new Cell(i, j,"EMPTY",0);
            }
        }
    }

    /**
     * Moves the specified worker to a new position on the grid.
     *
     * @param currentPlayer The current player making the move.
     * @param worker The worker to be moved.
     * @param newRow The new row position for the worker.
     * @param newCol The new column position for the worker.
     */
    public void moveWorker(Player currentPlayer, Worker worker, int newRow, int newCol) {
        if (!worker.getPlayer().equals(currentPlayer)) {
            System.out.println("You cannot move this worker. It doesn't belong to you.");
            return;
        }
        if (!isValidMove(currentPlayer, worker, newRow, newCol)) {
            System.out.println("Invalid move. Target cell is occupied, too far, or height difference is too high.");
            return;
        }
        // Mark the current cell as unoccupied
        cells[worker.getRow()][worker.getCol()].setWorker(null);
        cells[worker.getRow()][worker.getCol()].setOccupied(false);

        // Move the worker and mark the new cell as occupied
        worker.setPosition(newRow, newCol);
        cells[newRow][newCol].setWorker(worker);
        cells[newRow][newCol].setOccupied(true);
    }

    /**
     * Builds a block or dome at the specified location.
     *
     * @param currentPlayer The current player making the build action.
     * @param worker The worker performing the build action.
     * @param row The row of the target build location.
     * @param col The column of the target build location.
     */
    public void build(Player currentPlayer, Worker worker, int buildRow, int buildCol) {
        if (!worker.getPlayer().equals(currentPlayer)) {
            System.out.println("You cannot build with this worker. It doesn't belong to you.");
            return;
        }
        if (!isValidBuild(currentPlayer, worker, buildRow, buildCol)) {
            System.out.println("Invalid build. Target cell is occupied, too far, or already has a dome.");
            return;
        }
        Cell targetCell = cells[buildRow][buildCol];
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

    /**
     * Checks if a move is valid for the specified worker.
     *
     * @param currentPlayer The current player making the move.
     * @param worker The worker to be moved.
     * @param newRow The new row position for the worker.
     * @param newCol The new column position for the worker.
     * @return true if the move is valid; false otherwise.
     */
    public boolean isValidMove(Player currentPlayer, Worker worker, int newRow, int newCol) {
        int currentRow = worker.getRow();
        int currentCol = worker.getCol();
        if (!worker.getPlayer().equals(currentPlayer)) return false;
        if (Math.abs(newRow - currentRow) > 1 || Math.abs(newCol - currentCol) > 1) return false;
        if (cells[newRow][newCol].isOccupied()) return false;
        if (cells[newRow][newCol].hasDome()) return false;
        if (cells[newRow][newCol].getTowerHeight() - cells[currentRow][currentCol].getTowerHeight() > 1) return false;
        return true;
    }

    /**
     * Checks if building is valid at the specified location.
     *
     * @param currentPlayer The current player making the build.
     * @param worker The worker attempting to build.
     * @param buildRow The row of the target build location.
     * @param buildCol The column of the target build location.
     * @return true if the build is valid; false otherwise.
     */
    public boolean isValidBuild(Player currentPlayer, Worker worker, int buildRow, int buildCol) {
        int currentRow = worker.getRow();
        int currentCol = worker.getCol();
        if (!worker.getPlayer().equals(currentPlayer)) return false;
        if (buildRow == currentRow && buildCol == currentCol) return false;
        if (Math.abs(buildRow - currentRow) > 1 || Math.abs(buildCol - currentCol) > 1) return false;
        Cell targetCell = cells[buildRow][buildCol];
        if (targetCell.isOccupied() || targetCell.hasDome()) return false;
        if (targetCell.getTowerHeight() >= 4) return false;
        return true;
    }

    /**
     * Gets the cell at the specified row and column.
     *
     * @param row The row position of the cell.
     * @param col The column position of the cell.
     * @return The Cell at the specified position.
     */
    public Cell getCell(int row, int col) {
        return cells[row][col];
    }

    public int getRows() {
        return cells.length;
    }
    
    public int getCols() {
        return cells[0].length;
    }
    
}
