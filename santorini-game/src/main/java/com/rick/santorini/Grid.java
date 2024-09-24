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

    public void moveWorker(Worker worker, int newRow, int newCol) {
        cells[worker.getRow()][worker.getCol()].removeWorker();
        worker.setPosition(newRow, newCol);
        cells[newRow][newCol].setWorker(worker);
    }

    public void build(Worker worker, int row, int col) {
        cells[row][col].build();  // Build a block
    }

    // Check if a move is valid
    public boolean isValidMove(Worker worker, int newRow, int newCol) {
        int currentRow = worker.getRow();
        int currentCol = worker.getCol();
    
        // Check if the move is to an adjacent cell
        if (Math.abs(newRow - currentRow) > 1 || Math.abs(newCol - currentCol) > 1) {
            return false;
        }
    
        // Check if the target cell is occupied
        if (cells[newRow][newCol].getWorker() != null) {
            System.out.println("Target cell (" + newRow + ", " + newCol + ") is occupied.");
            return false;  // Move is invalid if the target cell is occupied
        } else {
            System.out.println("Target cell (" + newRow + ", " + newCol + ") is unoccupied.");
        }
    
        // Check if the height difference is greater than 1
        if (cells[newRow][newCol].getTowerHeight() - cells[currentRow][currentCol].getTowerHeight() > 1) {
            return false;
        }
    
        return true;
    }
    
    

    // Check if building a block is valid
    public boolean isValidBuild(Worker worker, int buildRow, int buildCol) {
        int currentRow = worker.getRow();
        int currentCol = worker.getCol();

        // Check if building in an adjacent cell
        if (Math.abs(buildRow - currentRow) > 1 || Math.abs(buildCol - currentCol) > 1) {
            return false;
        }

        // Check if the target cell is occupied
        if (cells[buildRow][buildCol].getWorker() != null) {
            return false;
        }

        // Check if building on a level-3 tower
        if (cells[buildRow][buildCol].getTowerHeight() >= 4) {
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
