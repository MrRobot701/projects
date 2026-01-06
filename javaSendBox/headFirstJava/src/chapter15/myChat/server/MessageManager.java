package chapter15.myChat.server;

import java.io.BufferedWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;
import java.util.ArrayList;
import java.util.List;

public class MessageManager {

    private final List<Socket> users;

    public MessageManager() {
        users = new ArrayList<>(10);
    }

    public void subscribe(Socket user) {
        users.add(user);
    }

    public void unsubscribe(Socket user) {
        users.remove(user);
    }

    public void notifyAllUsers(String message, String nickname) {
        BufferedWriter writer;
        for (Socket user: users) {
            try {
                writer = new BufferedWriter(new PrintWriter(user.getOutputStream()));
                writer.write(nickname + ": " + message + "\n");
                writer.flush();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
        System.out.println("All user have been notified.");
    }

    public int getNumberOfUsers() {
        return users.size();
    }
}
