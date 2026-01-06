package chapter15.dailyAdvice;

import javax.swing.*;
import java.awt.*;

public class Main {

    private JTextArea answer;
    private DailyAdviceClient client;
    private DailyAdviceServer server;

    public static void main(String[] args) {
        new Main();
    }

    public Main() {
        server = new DailyAdviceServer();
        Thread serverThread = new Thread(server::giveAdvice);
        serverThread.start();
        client = new DailyAdviceClient();
        setGui();
    }

    public void setGui() {
        JFrame frame = new JFrame("Client");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        JPanel panel = new JPanel();
        Box buttonBox = new Box(BoxLayout.Y_AXIS);
        JButton askAdviceButton = new JButton("Ask Advice");
        buttonBox.add(askAdviceButton);
        panel.add(buttonBox);
        frame.getContentPane().add(BorderLayout.EAST, panel);
        answer = new JTextArea(10, 20);
        askAdviceButton.addActionListener(e -> {
            String advice = client.getAdvice();
            answer.setText(advice);
        });
        frame.getContentPane().add(BorderLayout.CENTER, answer);
        frame.pack();
        frame.setVisible(true);
    }
}
