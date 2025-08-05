// PersistentClient.java
import java.io.*;
import java.net.*;

public class Client {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("localhost", 5000);
        System.out.println("Connected to server.");

        BufferedReader input = new BufferedReader(new InputStreamReader(socket.getInputStream()));
        PrintWriter output = new PrintWriter(socket.getOutputStream(), true);

        BufferedReader clientInput = new BufferedReader(new InputStreamReader(System.in));
        String clientMessage, serverMessage;

        while (true) {
            System.out.print("Client: ");
            clientMessage = clientInput.readLine();
            output.println(clientMessage);
            if (clientMessage.equalsIgnoreCase("exit")) {
                System.out.println("Client terminated the connection.");
                break;
            }

            serverMessage = input.readLine();
            if (serverMessage == null || serverMessage.equalsIgnoreCase("exit")) {
                System.out.println("Server disconnected.");
                break;
            }
            System.out.println("Server: " + serverMessage);
        }

        input.close();
        output.close();
        socket.close();
    }
}
