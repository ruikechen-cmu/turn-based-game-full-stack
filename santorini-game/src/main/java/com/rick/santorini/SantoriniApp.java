package com.rick.santorini;

import fi.iki.elonen.NanoHTTPD;
import java.io.IOException;
import java.util.List;
import java.util.Map;

public class SantoriniApp extends NanoHTTPD {
    private Game game;

    public SantoriniApp() throws IOException {
        super(8080);
        this.game = new Game(new Player("Player 1"), new Player("Player 2"));
        start(SOCKET_READ_TIMEOUT, false);
        System.out.println("Server started on http://localhost:8080");
    }

    @Override
    public Response serve(IHTTPSession session) {
        String uri = session.getUri();
        Method method = session.getMethod();

        Response response;

        try {
            if (Method.OPTIONS.equals(method)) {
                // 处理预检 OPTIONS 请求
                response = newFixedLengthResponse(Response.Status.OK, "application/json", "");
            } else if (Method.GET.equals(method) && "/".equals(uri)) {
                response = newFixedLengthResponse(Response.Status.OK, "text/html", generateWelcomePage());
            } else if (Method.GET.equals(method) && "/game-state".equals(uri)) {
                response = newFixedLengthResponse(Response.Status.OK, "application/json", game.getGameState().toJson());
            } else if (Method.GET.equals(method) && "/place-worker".equals(uri)) {
                response = handlePlaceWorker(session);
            } else if (Method.GET.equals(method) && "/move".equals(uri)) {
                response = handleMove(session);
            } else if (Method.GET.equals(method) && "/build".equals(uri)) {
                response = handleBuild(session);
            } else if (Method.GET.equals(method) && "/reset".equals(uri)) {
                response = resetGame();
            } else {
                response = newFixedLengthResponse(Response.Status.NOT_FOUND, "application/json", "{\"error\":\"Not Found\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            response = newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "application/json", "{\"error\":\"Internal server error\"}");
        }

        addCorsHeaders(response);
        return response;
    }

    private void addCorsHeaders(Response response) {
        response.addHeader("Access-Control-Allow-Origin", "*");
        response.addHeader("Access-Control-Allow-Methods", "GET, POST, OPTIONS");
        response.addHeader("Access-Control-Allow-Headers", "Content-Type, Authorization");
    }

    private String generateWelcomePage() {
        return "<html>" +
                "<head><title>Santorini Game Server</title></head>" +
                "<body>" +
                "<h1>Welcome to the Santorini Game Server</h1>" +
                "<p>Available endpoints:</p>" +
                "<ul>" +
                "<li><a href='/game-state'>/game-state</a> - Get the current game state</li>" +
                "<li><a href='/reset'>/reset</a> - Reset the game</li>" +
                "</ul>" +
                "</body>" +
                "</html>";
    }

    private Response handleMove(IHTTPSession session) {
    try {
        Map<String, List<String>> params = session.getParameters();

        // 从查询参数中获取值
        int workerIndex = Integer.parseInt(params.get("workerIndex").get(0));
        int newRow = Integer.parseInt(params.get("newRow").get(0));
        int newCol = Integer.parseInt(params.get("newCol").get(0));

        // 调用游戏逻辑
        boolean success = game.moveWorker(workerIndex, newRow, newCol);
        if (success) {
            return newFixedLengthResponse(Response.Status.OK, "application/json", game.getGameState().toJson());
        } else {
            return newFixedLengthResponse(Response.Status.BAD_REQUEST, "application/json", "{\"error\":\"Invalid move\"}");
        }
        } catch (Exception e) {
            e.printStackTrace();
            return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "application/json", "{\"error\":\"Failed to process move\"}");
        }
    }


    private Response handlePlaceWorker(IHTTPSession session) {
    try {
        Map<String, List<String>> params = session.getParameters();

            // 检查必要字段是否存在
            if (!params.containsKey("workerIndex") || !params.containsKey("row") || !params.containsKey("col")) {
                return newFixedLengthResponse(Response.Status.BAD_REQUEST, "application/json", "{\"error\":\"Missing required fields\"}");
            }

            // 提取参数值（只取第一个值）
            int workerIndex = Integer.parseInt(params.get("workerIndex").get(0));
            int row = Integer.parseInt(params.get("row").get(0));
            int col = Integer.parseInt(params.get("col").get(0));

            // 调用游戏逻辑
            boolean success = game.placeWorker(workerIndex, row, col);
            if (success) {
                return newFixedLengthResponse(Response.Status.OK, "application/json", game.getGameState().toJson());
            } else {
                return newFixedLengthResponse(Response.Status.BAD_REQUEST, "application/json", "{\"error\":\"Invalid worker placement\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "application/json", "{\"error\":\"Failed to place worker\"}");
        }
    }   

    private Response handleBuild(IHTTPSession session) {
        try {
            // 使用 getParameters() 替换 getParms()
            Map<String, List<String>> params = session.getParameters();

            // 检查必要字段是否存在
            if (!params.containsKey("workerIndex") || !params.containsKey("buildRow") || !params.containsKey("buildCol")) {
                return newFixedLengthResponse(Response.Status.BAD_REQUEST, "application/json", "{\"error\":\"Missing required fields\"}");
            }

            // 提取参数值，只取第一个值
            int workerIndex = Integer.parseInt(params.get("workerIndex").get(0));
            int buildRow = Integer.parseInt(params.get("buildRow").get(0));
            int buildCol = Integer.parseInt(params.get("buildCol").get(0));

            // 调用游戏逻辑处理建造动作
            boolean success = game.build(workerIndex, buildRow, buildCol);
            if (success) {
                return newFixedLengthResponse(Response.Status.OK, "application/json", game.getGameState().toJson());
            } else {
                return newFixedLengthResponse(Response.Status.BAD_REQUEST, "application/json", "{\"error\":\"Invalid build\"}");
            }
        } catch (Exception e) {
            e.printStackTrace();
            return newFixedLengthResponse(Response.Status.INTERNAL_ERROR, "application/json", "{\"error\":\"Failed to process build\"}");
        }
    }

    private Response resetGame() {
        this.game = new Game(new Player("Player 1"), new Player("Player 2"));
        return newFixedLengthResponse(Response.Status.OK, "application/json", game.getGameState().toJson());
    }
    

    // private Map<String, String> parseJson(String body) {
    //     Map<String, String> map = new HashMap<>();
    //     body = body.trim().substring(1, body.length() - 1);
    //     String[] pairs = body.split(",");
    //     for (String pair : pairs) {
    //         String[] keyValue = pair.split(":");
    //         String key = keyValue[0].trim().replace("\"", "");
    //         String value = keyValue[1].trim().replace("\"", "");
    //         map.put(key, value);
    //     }
    //     return map;
    // }

    public static void main(String[] args) {
        try {
            new SantoriniApp();
        } catch (IOException e) {
            System.err.println("Failed to start server: " + e.getMessage());
        }
    }
}
