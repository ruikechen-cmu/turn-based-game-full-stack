package com.rick.santorini;

import java.util.ArrayList;
import java.util.List;

public class GameState {
    private List<List<String>> board;  // 保存网格状态
    private String currentPlayer;      // 当前玩家
    private String currentAction;      // 当前操作 ("move" 或 "build")
    private boolean isGameOver;        // 游戏是否结束
    private String winner;             // 胜利者（如果有）

    public GameState(Grid grid, Player currentPlayer, String currentAction, boolean isGameOver, Player winner) {
        this.board = generateBoard(grid);
        this.currentPlayer = currentPlayer.getName();
        this.currentAction = currentAction;
        this.isGameOver = isGameOver;
        this.winner = (winner != null) ? winner.getName() : null;
    }

    /**
     * 根据 Grid 对象生成当前网格状态的二维字符串列表。
     */
    private List<List<String>> generateBoard(Grid grid) {
        List<List<String>> boardState = new ArrayList<>();
        for (int i = 0; i < grid.getRows(); i++) {
            List<String> row = new ArrayList<>();
            for (int j = 0; j < grid.getCols(); j++) {
                row.add(grid.getCell(i, j).toString());
            }
            boardState.add(row);
        }
        return boardState;
    }

    /**
     * 将 GameState 序列化为 JSON 格式字符串。
     */
    public String toJson() {
        StringBuilder json = new StringBuilder();
        json.append("{");
        json.append("\"board\":").append(boardToJson()).append(",");
        json.append("\"currentPlayer\":\"").append(currentPlayer).append("\",");
        json.append("\"currentAction\":\"").append(currentAction).append("\",");
        json.append("\"isGameOver\":").append(isGameOver).append(",");
        json.append("\"winner\":").append(winner != null ? "\"" + winner + "\"" : "null");
        json.append("}");
        return json.toString();
    }

    /**
     * 将 board 转换为 JSON 格式。
     */
    private String boardToJson() {
        StringBuilder json = new StringBuilder();
        json.append("[");
        for (int i = 0; i < board.size(); i++) {
            json.append("[");
            List<String> row = board.get(i);
            for (int j = 0; j < row.size(); j++) {
                json.append("\"").append(row.get(j)).append("\"");
                if (j < row.size() - 1) {
                    json.append(",");
                }
            }
            json.append("]");
            if (i < board.size() - 1) {
                json.append(",");
            }
        }
        json.append("]");
        return json.toString();
    }
}
