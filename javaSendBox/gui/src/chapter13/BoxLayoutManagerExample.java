package chapter13;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class BoxLayoutManagerExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Box Layout Manager");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);

        JPanel panelEast = new JPanel();
        panelEast.setBackground(Color.YELLOW);
        panelEast.setLayout(new BoxLayout(panelEast, BoxLayout.X_AXIS));
        JButton button1 = new JButton("Button 1");
        //button1.setMargin(new Insets(10, 10, 10, 10));
        JPanel buttonPanel = new JPanel();
        buttonPanel.setLayout(new BoxLayout(buttonPanel, BoxLayout.X_AXIS));
        buttonPanel.setBackground(Color.YELLOW);
        buttonPanel.add(button1);
        buttonPanel.setBorder(new EmptyBorder(10, 20, 10, 20));
        JButton button2 = new JButton("Button 2");
        JButton button3 = new JButton("Button 3");
        panelEast.add(button2);
        panelEast.add(button3);
        panelEast.add(buttonPanel);

        frame.getContentPane().add(BorderLayout.EAST, panelEast);
        frame.setVisible(true);
    }
}
