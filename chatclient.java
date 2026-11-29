
package chat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {

    private static final String SERVER_ADDRESS = "localhost";
    private static final int SERVER_PORT = 5000;

    public static void main(String[] args) {

        System.out.println("===== MULTITHREADED CHAT CLIENT =====");

        try (
                Socket socket = new Socket(SERVER_ADDRESS, SERVER_PORT);
                BufferedReader input = new BufferedReader(
                        new InputStreamReader(socket.getInputStream()));
                PrintWriter output = new PrintWriter(
                        socket.getOutputStream(), true);
                Scanner scanner = new Scanner(System.in)
        ) {

            System.out.print("Enter your username: ");
            String username = scanner.nextLine().trim();

            if (username.isEmpty()) {
                username = "Guest";
            }

            // Send username to the server
            output.println(username);

            System.out.println("Connected to chat server!");
            System.out.println("Type /exit to leave the chat.");
            System.out.println("--------------------------------");

            // Thread for receiving messages
            Thread receiveThread = new Thread(() -> {
                try {
                    String message;

                    while ((message = input.readLine()) != null) {
                        System.out.println(message);
                    }

                } catch (IOException e) {
                    System.out.println("Connection closed.");
                }
            });

            receiveThread.setDaemon(true);
            receiveThread.start();

            // Send messages to the server
            String message;

            while (scanner.hasNextLine()) {

                message = scanner.nextLine();

                output.println(message);

                if (message.equalsIgnoreCase("/exit")) {
                    break;
                }
            }

            System.out.println("You have left the chat.");

        } catch (IOException e) {

            System.out.println("Unable to connect to the server.");
            System.out.println("Please start ChatServer first.");
            System.out.println("Error: " + e.getMessage());
        }
    }
}
