package myChat.client;

import javax.swing.*;
import javax.swing.text.BadLocationException;
import javax.swing.text.Document;
import javax.swing.text.SimpleAttributeSet;
import javax.swing.text.StyleConstants;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.io.*;
import java.net.Socket;
import java.util.Arrays;

public class ChatClient {

    public static final String SERVER_IP = "192.168.0.104";
    public static final short TCP_PORT = 8080;

    public static final int FRAME_WIDTH = 350;
    public static final int FRAME_HEIGHT = 250;
    public static final int X = (Toolkit.getDefaultToolkit().getScreenSize().width - FRAME_WIDTH)/2;
    public static final int Y = (Toolkit.getDefaultToolkit().getScreenSize().height - FRAME_HEIGHT)/2;

    private JFrame mainFrame;
    private BufferedReader reader;
    private BufferedWriter writer;
    private JTextPane messagesPane;
    private JTextField messageField;
    private String nickname;

    public static void main(String[] args) {
        new ChatClient();
    }

    public ChatClient() {
        setUpNetworking();
        setUpGui();
        Thread messageCheckerThread = new Thread(new MessageReceiver());
        messageCheckerThread.start();
    }

    public void setUpGui() {
        mainFrame = new JFrame("Simple Chat Client");
        mainFrame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

        JPanel loginPanel = new JPanel();
        JTextField loginField = new JTextField(20);
        loginField.addActionListener(e -> {
            String nick = ((JTextField) e.getSource()).getText();
            if (!nick.contains(" ")) {
                nickname = nick;
                mainFrame.remove(loginPanel);
                sendRequest(nickname);
                setUpMainGui();
            } else {
                JOptionPane.showMessageDialog(loginPanel, "invalid name");
            }
        });
        JLabel loginLabel = new JLabel("Enter a nickname:");
        loginPanel.add(loginLabel);
        loginPanel.add(loginField);

        mainFrame.getContentPane().add(BorderLayout.CENTER, loginPanel);
        mainFrame.pack();
        mainFrame.setLocation(X, Y);
        mainFrame.setVisible(true);
    }

    public void setUpMainGui() {
        JPanel messagePanel = new JPanel();
        messagePanel.setLayout(new BoxLayout(messagePanel, BoxLayout.LINE_AXIS));
        messageField = new JTextField(20);
        JButton sendButton = new JButton("Send");
        sendButton.addActionListener(this::sendMessage);
        messageField.addActionListener(this::sendMessage);
        messagePanel.add(messageField);
        messagePanel.add(sendButton);
        mainFrame.getContentPane().add(BorderLayout.SOUTH, messagePanel);

        messagesPane = new JTextPane();
        messagesPane.setEditable(false);
        JScrollPane messagesScroller = new JScrollPane(messagesPane);
        messagesScroller.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);
        messagesScroller.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);
        mainFrame.getContentPane().add(BorderLayout.CENTER, messagesScroller);

        messageField.requestFocus();
        mainFrame.setSize(FRAME_WIDTH, FRAME_HEIGHT);
        mainFrame.setVisible(true);
    }

    public void sendMessage(ActionEvent event) {
        String message = messageField.getText();
        sendRequest(message);
        messageField.setText("");
        messageField.requestFocus();
    }

    public void setUpNetworking() {
        try {
            Socket socket = new Socket(SERVER_IP, TCP_PORT);
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new BufferedWriter(new PrintWriter(socket.getOutputStream()));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void sendRequest(String message) {
        try {
            writer.write(message + "\n");
            writer.flush();
            System.out.println("The message is sent: " + message);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private class MessageReceiver implements Runnable {
        @Override
        public void run() {
            String message;
            try{
                while ((message = reader.readLine()) != null) {
                    processMessage(message);
                }
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        private void processMessage(String message) {
            int messageEnd = message.length() - 9;
            int messageStart = message.indexOf(":") + 1;
            String nickname = message.substring(0, messageStart);
            Color color = extractColor(message.substring(messageEnd));
            message = message.substring(messageStart, messageEnd);
            appendMessageToMessagePane(nickname, message, color);
        }

        private void appendMessageToMessagePane(String nickname, String message, Color color) {
            try {
                SimpleAttributeSet attributeSet = new SimpleAttributeSet();
                StyleConstants.setForeground(attributeSet, color);
                messagesPane.setCharacterAttributes(attributeSet, true);
                Document document = messagesPane.getStyledDocument();
                document.insertString(document.getLength(), nickname, attributeSet);
                document.insertString(document.getLength(), message + "\n", new SimpleAttributeSet());
            } catch (BadLocationException e) {
                e.printStackTrace();
            }
        }

        private Color extractColor(String RGBString) {
            int[] rgb = Arrays.stream(RGBString.split("(?<=\\G.{3})"))
                    .mapToInt(Integer::parseInt)
                    .toArray();
            return new Color(rgb[0], rgb[1], rgb[2]);
        }
    }
}
