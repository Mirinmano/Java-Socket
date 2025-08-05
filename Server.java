// PersistentServer.java
import java.io.*;
import java.net.*;

public class Server {
    public static void main(String[] args) throws IOException {
        ServerSocket serverSocket = new ServerSocket(5000);
        System.out.println("Server started on port 5000. Waiting for client...");

        Socket clientSocket = serverSocket.accept();
        System.out.println("Client connected.");

        BufferedReader input = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
        PrintWriter output = new PrintWriter(clientSocket.getOutputStream(), true);

        BufferedReader serverInput = new BufferedReader(new InputStreamReader(System.in));
        String clientMessage, serverMessage;

        while (true) {
            clientMessage = input.readLine();
            if (clientMessage == null || clientMessage.equalsIgnoreCase("exit")) {
                System.out.println("Client disconnected.");
                break;
            }
            System.out.println("Client: " + clientMessage);

            System.out.print("Server: ");
            serverMessage = serverInput.readLine();
            output.println(serverMessage);
            if (serverMessage.equalsIgnoreCase("exit")) {
                System.out.println("Server terminated the connection.");
                break;
            }
        }

        input.close();
        output.close();
        clientSocket.close();
        serverSocket.close();
    }
}
