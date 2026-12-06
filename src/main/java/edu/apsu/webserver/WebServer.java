package edu.apsu.webserver;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.util.Random;

public class WebServer {

    private static final int PORT = 8000;
    
    private static final Random RANDOM = new Random();

    public static void main(String[] args) throws IOException {

        HttpServer server = HttpServer.create(new InetSocketAddress("0.0.0.0", PORT), 0);
        server.createContext("/", WebServer::handle);
        server.start();

        System.out.println("Listening on port " + PORT);
        System.out.println("Open http://localhost:" + PORT + " in a browser");
    }

    private static void handle(HttpExchange exchange) throws IOException {

        System.out.println("Request from " + exchange.getRemoteAddress() + " for " + exchange.getRequestURI());

        if (!exchange.getRequestURI().getPath().equals("/")) {
            exchange.sendResponseHeaders(404, -1);
            exchange.close();
            return;
        }

final String[] quotes = {
    "It does not matter how slowly you go as long as you do not stop. — Confucius",
    "You don't have to be great to start, but you have to start to be great. — Zig Ziglar",
    "Success is not final, failure is not fatal: It is the courage to continue that counts. — Winston Churchill",
    "When it is dark enough, you can see the stars. — Ralph Waldo Emerson",
    "My mission in life is not merely to survive, but to thrive. — Maya Angelou"
};

int quoteNum = RANDOM.nextInt(quotes.length);
String message = "<html>"
        + "<h1 style='text-align:center'>Quote " + (quoteNum + 1) + "</h1>"
        + "<p style='text-align:center'>" + quotes[quoteNum] + "</p>"
        + "</html>";

System.out.println("Sent quote: " + quotes[quoteNum]);
        
        byte[] body = message.getBytes(StandardCharsets.UTF_8);

        exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
        exchange.getResponseHeaders().set("Cache-Control", "no-store");
        exchange.sendResponseHeaders(200, body.length);

        try (OutputStream out = exchange.getResponseBody()) {
            out.write(body);
        }
    }
}