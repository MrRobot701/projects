package chapter15.myChat.server;

import chapter15.myChat.client.ChatClient;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class ChatServer {

    private final MessageManager messageManager;

    public static void main(String[] args) {
        ChatServer chatServer = new ChatServer();
        chatServer.start();
    }

    public ChatServer() {
        messageManager = new MessageManager();
    }

    public void start() {
        try {
            ServerSocket serverSocket = new ServerSocket(ChatClient.TCP_PORT);
            while (true) {
                Socket user = serverSocket.accept();
                messageManager.subscribe(user);
                System.out.println("The " + messageManager.getNumberOfUsers() + " user has connected");
                Thread clientThread = new Thread(new ClientHandler(user, messageManager));
                clientThread.setName("user" + messageManager.getNumberOfUsers());
                clientThread.start();
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
