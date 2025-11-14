package socket;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.time.LocalDateTime;
import java.util.Random;

public class Server {

    public static void main(String[] args) {
        new Server().start(8080);
    }

    public void start(int port) {
        try (ServerSocket server = new ServerSocket(port)) {
            System.out.println("HTTP сервер запущен на порту " + port);

            while (true) {
                Socket client = server.accept();
                handleClient(client);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void handleClient(Socket client) {
        try (
                BufferedReader reader = new BufferedReader(new InputStreamReader(client.getInputStream()));
                BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(client.getOutputStream()))
        ) {
            String requestLine = reader.readLine();

            if (requestLine == null || requestLine.isEmpty()) {
                client.close();
                return;
            }

            String[] parts = requestLine.split(" ");
            String path = parts.length > 1 ? parts[1] : "/";

            String response = route(path);

            writer.write("HTTP/1.1 200 OK\r\n");
            writer.write("Content-Type: text/plain; charset=utf-8\r\n");
            writer.write("Content-Length: " + response.getBytes().length + "\r\n");
            writer.write("\r\n");
            writer.write(response);
            writer.flush();

            client.close();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private String route(String path) {
        switch (path) {
            case "/hello":
                return "Привет";
            case "/time":
                return "Текущее время: " + LocalDateTime.now();
            case "/random":
                return "Случайное число: " + new Random().nextInt(1000);
            default:
                return "Страница не найдена: " + path;
        }
    }
}
