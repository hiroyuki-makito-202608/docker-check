import com.sun.net.httpserver.HttpServer;
import com.sun.net.httpserver.HttpExchange;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class Main {
    public static void main(String[] args) throws Exception {
        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", (HttpExchange exchange) -> {
            String html = "<!DOCTYPE html>"
                    + "<html><head><meta charset=\"UTF-8\"><title>Docker確認課題</title></head>"
                    + "<body><h1>GitHubとDockerの確認課題</h1>"
                    + "<p>Javaプログラムから表示しています</p>"
                    + "<p>2回目のコミットで追加しました</p></body></html>";
            byte[] response = html.getBytes("UTF-8");

            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=UTF-8");
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(response);
            }
        });
        server.start();
        System.out.println("Server started on port 8080");
    }
}
