package com.rick.santorini;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    private Cell[][] grid;  // 保存网格状态
    private String currentPlayer;      // 当前玩家 ("A" 或 "B")
    private List<Position> validMoves; // 当前玩家的有效移动位置
    private List<Position> validBuilds; // 当前玩家的有效建造位置
    private String currentAction;
    private String winner;             // 胜利者（"A", "B" 或 null）

    public GameState(Grid grid, Player currentPlayer, String currentAction, boolean isGameOver, Player winner) {
        this.grid = generateGrid(grid);
        this.currentPlayer = currentPlayer == null ? null : (currentPlayer.getName().equals("Player 1") ? "A" : "B");
        this.winner = winner == null ? null : (winner.getName().equals("Player 1") ? "A" : "B");
        this.validMoves = currentAction.equals("move") ? generateValidMoves(grid, currentPlayer) : new ArrayList<>();
        this.validBuilds = currentAction.equals("build") ? generateValidBuilds(grid, currentPlayer) : new ArrayList<>();
        this.currentAction= currentAction;
    }

    /**
     * 将 GameState 转换为 JSON 格式字符串。
     */
    public String toJson() {
        StringBuilder json = new StringBuilder();
        json.append("{");
        json.append("\"grid\":").append(gridToJson()).append(",");
        json.append("\"currentPlayer\":\"").append(currentPlayer).append("\",");
        json.append("\"currentAction\":\"").append(currentAction).append("\",");
        json.append("\"validMoves\":").append(validMovesToJson()).append(",");
        json.append("\"validBuilds\":").append(validBuildsToJson()).append(",");
        json.append("\"winner\":").append(winner != null ? "\"" + winner + "\"" : "null");
        json.append("}");
        return json.toString();
    }

    /**
     * 根据 Grid 对象生成当前网格状态。
     */
    private Cell[][] generateGrid(Grid grid) {
        Cell[][] result = new Cell[grid.getRows()][grid.getCols()];
        for (int i = 0; i < grid.getRows(); i++) {
            for (int j = 0; j < grid.getCols(); j++) {
                Cell cell = grid.getCell(i, j);
                result[i][j] = cell; // 直接引用 Grid 的单元格
            }
        }
        return result;
    }

    // /**
    //  * 获取单元格的状态。
    //  */
    // private String getCellState(Cell cell) {
    //     if (cell.hasDome()) {
    //         return "DOME";
    //     } else if (cell.isOccupied()) {
    //         Worker worker = cell.getWorker();
    //         if (worker != null && worker.getPlayer() != null) {
    //             return worker.getPlayer().getName().equals("Player 1") ? "WORKER_A" : "WORKER_B";
    //         } else {
    //             return "EMPTY"; // 防止未正确设置工人时出现空指针异常
    //         }
    //     } else if (cell.getTowerHeight() > 0) {
    //         return "TOWER";
    //     } else {
    //         return "EMPTY";
    //     }
    // }

    /**
     * 计算有效移动位置。
     */
    private List<Position> generateValidMoves(Grid grid, Player currentPlayer) {
        List<Position> moves = new ArrayList<>();
        for (Worker worker : currentPlayer.getWorkers()) {
            if (worker == null) continue;
            int row = worker.getRow();
            int col = worker.getCol();

            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (i == 0 && j == 0) continue;
                    int newRow = row + i;
                    int newCol = col + j;
                    if (newRow >= 0 && newRow < grid.getRows() && newCol >= 0 && newCol < grid.getCols()) {
                        if (grid.isValidMove(currentPlayer, worker, newRow, newCol)) {
                            moves.add(new Position(newRow, newCol));
                        }
                    }
                }
            }
        }
        return moves;
    }

    /**
     * 计算有效建造位置。
     */
    private List<Position> generateValidBuilds(Grid grid, Player currentPlayer) {
        List<Position> builds = new ArrayList<>();
        for (Worker worker : currentPlayer.getWorkers()) {
            if (worker == null) continue;
            int row = worker.getRow();
            int col = worker.getCol();

            for (int i = -1; i <= 1; i++) {
                for (int j = -1; j <= 1; j++) {
                    if (i == 0 && j == 0) continue;
                    int buildRow = row + i;
                    int buildCol = col + j;
                    if (buildRow >= 0 && buildRow < grid.getRows() &&
                    buildCol >= 0 && buildCol < grid.getCols() &&
                    grid.isValidBuild(currentPlayer, worker, buildRow, buildCol)) {
                    builds.add(new Position(buildRow, buildCol));
                    }
                }
            }
        }
        return builds;
    }

    /**
     * 转换网格为 JSON。
     */
    private String gridToJson() {
        StringBuilder json = new StringBuilder();
        json.append("[");
        for (int i = 0; i < grid.length; i++) {
            json.append("[");
            for (int j = 0; j < grid[i].length; j++) {
                Cell cell = grid[i][j];
                json.append("{");
                json.append("\"x\":").append(cell.getRow()).append(",");
                json.append("\"y\":").append(cell.getCol()).append(",");
                json.append("\"state\":\"").append(cell.getState()).append("\",");
                json.append("\"height\":").append(cell.getTowerHeight());
                json.append("}");
                if (j < grid[i].length - 1) json.append(",");
            }
            json.append("]");
            if (i < grid.length - 1) json.append(",");
        }
        json.append("]");
        return json.toString();
    }

    /**
     * 转换有效移动位置为 JSON。
     */
    private String validMovesToJson() {
        StringBuilder json = new StringBuilder();
        json.append("[");
        for (int i = 0; i < validMoves.size(); i++) {
            Position pos = validMoves.get(i);
            json.append("{\"x\":").append(pos.getX()).append(",\"y\":").append(pos.getY()).append("}");
            if (i < validMoves.size() - 1) json.append(",");
        }
        json.append("]");
        return json.toString();
    }

    /**
     * 转换有效建造位置为 JSON。
     */
    private String validBuildsToJson() {
        StringBuilder json = new StringBuilder();
        json.append("[");
        for (int i = 0; i < validBuilds.size(); i++) {
            Position pos = validBuilds.get(i);
            json.append("{\"x\":").append(pos.getX()).append(",\"y\":").append(pos.getY()).append("}");
            if (i < validBuilds.size() - 1) json.append(",");
        }
        json.append("]");
        return json.toString();
    }

    public Cell[][] getGrid() {
        return this.grid;
    }
    
}
