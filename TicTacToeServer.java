import com.example.tictactoe;

import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpHandler;
import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class TicTacToeServer {
    private static TicTacToe game = new TicTacToe();

    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
        server.createContext("/move", new MoveHandler());
        server.createContext("/reset", new ResetHandler());
        server.setExecutor(null);
        server.start();
        System.out.println("Server started at port 8000...");
    }

    static class MoveHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange t) throws IOException {
            String response;
            if (t.getRequestMethod().equals("POST")) {
                // Parse request parameters
                // Example: /move?row=0&col=1
                String query = t.getRequestURI().getQuery();
                int row = Integer.parseInt(query.split("&")[0].split("=")[1]);
                int col = Integer.parseInt(query.split("&")[1].split("=")[1]);
                char player = game.getCurrentPlayer();
                boolean validMove = game.makeMove(row, col);
                if (validMove) {
                    game.switchPlayer();
                }
                response = String.format("{\"validMove\": %s}", validMove);
            } else {
                response = "Invalid request";
            }
            sendResponse(t, response);
        }
    }

    static class ResetHandler implements HttpHandler {
        @Override
        public void handle(HttpExchange t) throws IOException {
            game = new TicTacToe();
            sendResponse(t, "Game reset");
        }
    }

    private static void sendResponse(HttpExchange t, String response) throws IOException {
        t.sendResponseHeaders(200, response.length());
        OutputStream os = t.getResponseBody();
        os.write(response.getBytes());
        os.close();
    }
}
