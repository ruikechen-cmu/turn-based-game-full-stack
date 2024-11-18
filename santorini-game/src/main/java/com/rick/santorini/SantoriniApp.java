package com.rick.santorini;

import fi.iki.elonen.NanoHTTPD;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

public class SantoriniApp extends NanoHTTPD {
    private Game game;

    public SantoriniApp() throws IOException {
        super(8080); // 监听端口 8080
        this.game = new Game(new Player("Player 1"), new Player("Player 2"));
        start(NanoHTTPD.SOCKET_READ_TIMEOUT, false);
        System.out.println("Server started on http://localhost:8080/");
    }

    @Override
    public Response serve(IHTTPSession session) {
        String uri = session.getUri();
        Method method = session.getMethod();

        try {
            if (Method.GET.equals(method) && "/game-state".equals(uri)) {
                return newFixedLengthResponse(Response.Status.OK, "application/json", getGameStateJson());
            } else if (Method.POST.equals(method) && "/move".equals(uri)) {
                return handleMove(session);
            } else if (Method.POST.equals(method) && "/build".equals(uri)) {
                return handleBuild(session);
            } else if (Method.POST.equals(method) && "/reset".equals(uri)) {
                return resetGame();
            }
        } catch (Exception e) {
            e.printStackTrace();
            return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "application/json", "{\"error\":\"Internal server error\"}");
        }

        return newFixedLengthResponse(Response.Status.NOT_FOUND, "application/json", "{\"error\":\"Not Found\"}");
    }

    private String getGameStateJson() {
        StringBuilder json = new StringBuilder();
        json.append("{");
        json.append("\"board\":").append(gridToJson()).append(",");
        json.append("\"currentPlayer\":\"").append(game.getCurrentPlayer().getName()).append("\",");
        json.append("\"isGameOver\":").append(game.isGameOver()).append(",");
        json.append("\"winner\":").append(game.getWinner() != null ? "\"" + game.getWinner().getName() + "\"" : "null");
        json.append("}");
        return json.toString();
    }

    private String gridToJson() {
        StringBuilder json = new StringBuilder();
        json.append("[");
        for (int i = 0; i < game.getGrid().getRows(); i++) {
            json.append("[");
            for (int j = 0; j < game.getGrid().getCols(); j++) {
                json.append("\"").append(game.getGrid().getCell(i, j).toString()).append("\"");
                if (j < game.getGrid().getCols() - 1) json.append(",");
            }
            json.append("]");
            if (i < game.getGrid().getRows() - 1) json.append(",");
        }
        json.append("]");
        return json.toString();
    }

    private Response handleMove(IHTTPSession session) {
        try {
            session.parseBody(new HashMap<>());
            String body = session.getQueryParameterString();
            Map<String, String> data = parseJson(body);

            int workerIndex = Integer.parseInt(data.get("workerIndex"));
            int newRow = Integer.parseInt(data.get("newRow"));
            int newCol = Integer.parseInt(data.get("newCol"));

            boolean success = game.moveWorker(workerIndex, newRow, newCol);
            if (success) {
                return newFixedLengthResponse(Response.Status.OK, "application/json", getGameStateJson());
            } else {
                return newFixedLengthResponse(Response.Status.BAD_REQUEST, "application/json", "{\"error\":\"Invalid move\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "application/json", "{\"error\":\"Failed to parse move\"}");
        }
    }

    private Response handleBuild(IHTTPSession session) {
        try {
            session.parseBody(new HashMap<>());
            String body = session.getQueryParameterString();
            Map<String, String> data = parseJson(body);

            int workerIndex = Integer.parseInt(data.get("workerIndex"));
            int buildRow = Integer.parseInt(data.get("buildRow"));
            int buildCol = Integer.parseInt(data.get("buildCol"));

            boolean success = game.build(workerIndex, buildRow, buildCol);
            if (success) {
                return newFixedLengthResponse(Response.Status.OK, "application/json", getGameStateJson());
            } else {
                return newFixedLengthResponse(Response.Status.BAD_REQUEST, "application/json", "{\"error\":\"Invalid build\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "application/json", "{\"error\":\"Failed to parse build\"}");
        }
    }

    private Response resetGame() {
        this.game = new Game(new Player("Player 1"), new Player("Player 2"));
        return newFixedLengthResponse(Response.Status.OK, "application/json", getGameStateJson());
    }

    private Map<String, String> parseJson(String body) {
        Map<String, String> map = new HashMap<>();
        body = body.trim().substring(1, body.length() - 1); // 去掉开头和结尾的 {}
        String[] pairs = body.split(","); // 分割键值对
        for (String pair : pairs) {
            String[] keyValue = pair.split(":");
            String key = keyValue[0].trim().replace("\"", ""); // 去掉引号
            String value = keyValue[1].trim().replace("\"", ""); // 去掉引号
            map.put(key, value);
        }
        return map;
    }

    public static void main(String[] args) {
        try {
            new SantoriniApp();
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
        }
    }
}
