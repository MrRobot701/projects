package chapter15.simpleChat;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class SimpleChatServer {

    public static void main(String[] args) {
        new SimpleChatServer();
    }

    public SimpleChatServer() {
        start();
    }

    public void start() {
        try {
            ServerSocket serverSocket = new ServerSocket(8080);
            Socket clientSocket = serverSocket.accept();
            while (true) {
                InputStreamReader inputStreamReader = new InputStreamReader(clientSocket.getInputStream());
                BufferedReader reader = new BufferedReader(inputStreamReader);
                String message = reader.readLine();
                System.out.println(message);
                //reader.close();
            }
        } catch (IOException e) {
            System.out.println("exception oops");
            e.printStackTrace();
        }
    }
}
