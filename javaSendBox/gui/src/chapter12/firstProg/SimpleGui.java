package chapter12.firstProg;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class SimpleGui {
    public static void main(String[] args) {
        SimpleGui simpleGui = new SimpleGui();
    }

    public SimpleGui() {
        JFrame frame = new JFrame("My frame");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(600, 300);

        MyPanel panel = new MyPanel();
        Container container = frame.getContentPane();
        container.add(panel);

        JButton button = new JButton("click me");
        button.setSize(100, 50);
        button.addActionListener(new MyActionListener(panel));

        panel.add(button);

        frame.setVisible(true);
    }

    private class MyActionListener implements ActionListener {
        private String text = "I've been clicked";
        private JPanel panel;

        public MyActionListener(JPanel panel) {
            this.panel = panel;
        }

        @Override
        public void actionPerformed(ActionEvent e) {
            JButton button = (JButton)e.getSource();

            String tempText = this.text;
            this.text = button.getText();
            button.setText(tempText);

            panel.repaint();
        }
    }
}
