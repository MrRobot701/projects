package chapter12.secondProg;

import javax.swing.*;
import java.awt.*;

public class SimpleAnimation {
    private int x = 100;
    private int y = 100;

    public static void main(String[] args) {
        SimpleAnimation simpleAnimation = new SimpleAnimation();
        simpleAnimation.go();
    }

    public void go() {
        JFrame frame = new JFrame("simple animation");
        frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        MyDrawingPanel drawingPanel = new MyDrawingPanel();
        frame.getContentPane().add(drawingPanel);
        frame.setSize(500, 500);
        frame.setVisible(true);
        animate(drawingPanel, 15);
    }

    public void animate(MyDrawingPanel drawingPanel, int times) {
        int path = 4*230;
        for (int i = 0; i < times*path; i++) {
            cycle(i%path, drawingPanel);
            try {
                Thread.sleep(1);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }

    private void cycle(int i, MyDrawingPanel drawingPanel) {
        if (i < 230) {
            y++;
        } else if (i < 2*230) {
            x++;
        } else if (i < 3*230) {
            y--;
        } else if (i < 4*230) {
            x--;
        }
        drawingPanel.repaint();
    }

    private class MyDrawingPanel extends JPanel {

        @Override
        public void paintComponent(Graphics graphics) {
            super.paintComponent(graphics);
            graphics.setColor(Color.RED);
            graphics.fillOval(x, y, 50, 50);
        }
    }
}
