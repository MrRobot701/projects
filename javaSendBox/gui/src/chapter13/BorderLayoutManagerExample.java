package chapter13;

import javax.swing.*;
import java.awt.*;

public class BorderLayoutManagerExample {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Border Layout Manager");

        JButton east = new JButton("East");
        JButton west = new JButton("West");
        JButton north = new JButton("North");
        JButton south = new JButton("South");
        JButton center = new JButton("Center");

        Container container = frame.getContentPane();
        container.add(BorderLayout.EAST, east);
        container.add(BorderLayout.WEST, west);
        container.add(BorderLayout.NORTH, north);
        container.add(BorderLayout.SOUTH, south);
        container.add(BorderLayout.CENTER, center);

        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        frame.setVisible(true);
    }
}
