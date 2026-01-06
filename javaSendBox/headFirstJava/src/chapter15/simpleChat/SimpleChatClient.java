package chapter15.simpleChat;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.Socket;

public class SimpleChatClient {

    private JTextField message;
    private PrintWriter writer;
    private Socket socket;
    private static final String HOST_IP = "localhost";

    public static void main(String[] args) {
        SimpleChatClient client = new SimpleChatClient();
        client.setUpNetWorking();
        client.setUpGui();
    }

    public void setUpGui() {
        JFrame frame = new JFrame("Chat Client");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        message = new JTextField(20);
        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(e -> {
            writer.println(message.getText());
            writer.flush();
            message.setText("");
            message.requestFocus();
        });
        JPanel panel = new JPanel();
        panel.add(message);
        panel.add(sendButton);
        frame.getContentPane().add(BorderLayout.NORTH, panel);
        frame.pack();
        frame.setVisible(true);
    }

    public void setUpNetWorking() {
        try {
            socket = new Socket(HOST_IP, 8080);
            writer = new PrintWriter(socket.getOutputStream());
            System.out.println("The networking established");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
