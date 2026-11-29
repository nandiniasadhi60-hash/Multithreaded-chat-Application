
package chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public class ClientHandler implements Runnable {

    // Store all connected clients safely
    private static final Set<ClientHandler> clients =
            ConcurrentHashMap.newKeySet();

    private Socket socket;
    private BufferedReader input;
    private PrintWriter output;
    private String username;

    public ClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {
            input = new BufferedReader(
                    new InputStreamReader(socket.getInputStream())
            );

            output = new PrintWriter(
                    socket.getOutputStream(), true
            );

            // Receive username from client
            username = input.readLine();

            if (username == null || username.trim().isEmpty()) {
                username = "Guest";
            }

            clients.add(this);

            broadcast(username + " joined the chat!");

            String message;

            // Receive messages from this client
            while ((message = input.readLine()) != null) {

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }

                broadcast(username + ": " + message);
            }

        } catch (IOException e) {

            System.out.println(
                    "Client disconnected: " + e.getMessage()
            );

        } finally {

            // Remove client and close connection
            clients.remove(this);

            if (username != null) {
                broadcast(username + " left the chat.");
            }

            try {
                socket.close();
            } catch (IOException e) {
                System.out.println("Error closing client socket.");
            }
        }
    }

    // Send message to all connected clients
    private void broadcast(String message) {

        for (ClientHandler client : clients) {

            if (client.output != null) {
                client.output.println(message);
            }
        }
    }
}
