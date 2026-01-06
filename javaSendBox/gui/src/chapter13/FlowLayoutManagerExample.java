package chapter13;

import javax.swing.*;
import java.awt.*;

public class FlowLayoutManagerExample {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Flow Layout Manager");

        JPanel panelEast = new JPanel();
        panelEast.setBackground(Color.RED);
        panelEast.add(new JButton("Button 1"));
        panelEast.add(new JButton("Button 2"));
        panelEast.add(new JButton("Button 3"));

        JPanel panelWest = new JPanel();
        panelWest.setBackground(Color.BLUE);
        panelWest.add(new JButton("Button 4"));
        panelWest.add(new JButton("Button 5"));
        panelWest.add(new JButton("Button 6"));

        JPanel panelCenter = new JPanel();
        panelCenter.setBackground(Color.GREEN);
        panelCenter.add(new JButton("Button 7"));
        panelCenter.add(new JButton("Button 8"));
        panelCenter.add(new JButton("Button 9"));

        frame.getContentPane().add(BorderLayout.EAST, panelEast);
        frame.getContentPane().add(BorderLayout.WEST, panelWest);
        frame.getContentPane().add(BorderLayout.CENTER, panelCenter);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(900, 500);
        frame.setVisible(true);
    }
}
