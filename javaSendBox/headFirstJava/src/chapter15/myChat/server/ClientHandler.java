package chapter15.myChat.server;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.Random;

public class ClientHandler implements Runnable {

    private final Socket socketToClient;
    private final MessageManager messageManager;
    private String userNickname;
    private String userColor;

    public ClientHandler(Socket socketToClient, MessageManager messageManager) {
        this.socketToClient = socketToClient;
        this.messageManager = messageManager;
        generateColor();
    }

    @Override
    public void run() {
        BufferedReader reader;
        String message;
        String userId = Thread.currentThread().getName();
        try {
            reader = new BufferedReader(new InputStreamReader(socketToClient.getInputStream()));
            while ((message = reader.readLine()) != null) {
                if (userNickname != null) {
                    message += userColor;
                    messageManager.notifyAllUsers(message, userNickname);
                    System.out.println("All users are notified of the message: " + message);
                } else {
                    userNickname = message;
                    System.out.println("The user's name is " + userNickname);
                }
            }
        } catch (IOException e) {
            messageManager.unsubscribe(socketToClient);
            //e.printStackTrace();
        }
    }

    public void generateColor() {
        int[] color = new int[3];
        Random random = new Random();
        int r = random.nextInt(256);
        int g = random.nextInt(256);
        int b = random.nextInt(256);
        color[0] = r;
        color[1] = g;
        color[2] = b;
        this.userColor = getColorAsString(color);
    }

    public String getColorAsString(int[] color) {
        StringBuilder stringBuilder = new StringBuilder(9);
        for (int c: color) {
            stringBuilder.append(padWithZeros(Integer.toString(c)));
        }
        return stringBuilder.toString();
    }

    private String padWithZeros(String number) {
        StringBuilder stringBuilder = new StringBuilder(3);
        stringBuilder.append(number);
        while (stringBuilder.length() < 3) {
            stringBuilder.insert(0, "0");
        }
        return stringBuilder.toString();
    }
}
