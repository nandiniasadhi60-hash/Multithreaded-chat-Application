
package chat;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {

    private static final int PORT = 5000;

    public static void main(String[] args) {

        System.out.println("Starting Chat Server...");

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {

            System.out.println("Chat Server started successfully!");
            System.out.println("Server is listening on port " + PORT);
            System.out.println("Waiting for clients...");

            while (true) {

                Socket clientSocket = serverSocket.accept();

                System.out.println(
                    "Client connected: "
                    + clientSocket.getInetAddress()
                );

                ClientHandler handler =
                    new ClientHandler(clientSocket);

                Thread thread = new Thread(handler);

                thread.start();
            }

        } catch (IOException e) {

            System.out.println("Unable to start server.");
            System.out.println("Error: " + e.getMessage());
        }
    }
}