package lesson7;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.MouseEvent;
import java.io.IOException;

public class AutoProg {

    public static Robot robot;

    public static void main(String[] args) {
        AutoProg prog = new AutoProg();
        prog.start();
    }

    public void start() {
        try {
            robot = new Robot();
        } catch (AWTException e) {
            e.printStackTrace();
        }

        JFrame robotFrame = new JFrame("My Robot Prog");
        robotFrame.setUndecorated(true);
        robotFrame.setAlwaysOnTop(true);
        robotFrame.setLocation(0, 0);
        robotFrame.setLayout(new FlowLayout());

        JButton[] buttons = new JButton[5];
        for (int i = 0; i < buttons.length; i++) {
            buttons[i] = new JButton();
            buttons[i].setName("b"+i);
            buttons[i].addActionListener(new MyActionListener());
            robotFrame.getContentPane().add(buttons[i]);
        }

        buttons[0].setText("Browser");
        buttons[1].setText("Mouse");
        buttons[2].setText("Calculator");
        buttons[3].setText("Flickering");
        buttons[4].setText("Exit");

        robotFrame.pack();
        robotFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        robotFrame.setVisible(true);
    }

    private class MyActionListener implements ActionListener {

        @Override
        public void actionPerformed(ActionEvent e) {
            JButton button = (JButton) e.getSource();
            String buttonName = button.getName();
            if (buttonName.equals("b0")){
                try {
                    String path = "C:\\Program Files\\Google\\Chrome\\Application\\";
                    String url = "http:\\youtube.com";
                    ProcessBuilder processBuilder = new ProcessBuilder(path + "chrome.exe", url);
                    processBuilder.start();
                } catch (IOException exception) {
                    exception.printStackTrace();
                }
            } else if (buttonName.equals("b1")) {
                for (int i = 500; i >= 0; i--) {
                    robot.mouseMove(i,i);
                    robot.delay(5);
                }
                robot.mouseMove(50, 25);
                robot.mousePress(MouseEvent.BUTTON1_DOWN_MASK);
                robot.delay(200);
                robot.mouseRelease(MouseEvent.BUTTON1_DOWN_MASK);
            } else if (buttonName.equals("b2")) {
                try {
                    ProcessBuilder processBuilder = new ProcessBuilder("calc");
                    processBuilder.start();
                    robot.delay(5000);
                    robot.keyPress(KeyEvent.VK_ALT);
                    robot.delay(100);
                    robot.keyPress(KeyEvent.VK_F4);
                    robot.delay(100);
                    robot.keyRelease(KeyEvent.VK_F4);
                    robot.delay(100);
                    robot.keyRelease(KeyEvent.VK_ALT);
                    robot.delay(100);
                } catch (IOException exception) {
                    exception.printStackTrace();
                }
            } else if (buttonName.equals("b3")) {
                for (int i = 0; i < 10; i++) {
                    robot.keyPress(KeyEvent.VK_CAPS_LOCK);
                    robot.delay(500);
                    robot.keyRelease(KeyEvent.VK_CAPS_LOCK);

                    robot.keyPress(KeyEvent.VK_NUM_LOCK);
                    robot.delay(500);
                    robot.keyRelease(KeyEvent.VK_NUM_LOCK);

                    robot.keyPress(KeyEvent.VK_SCROLL_LOCK);
                    robot.delay(500);
                    robot.keyRelease(KeyEvent.VK_SCROLL_LOCK);
                }
            } else  if (buttonName.equals("b4")) {
                System.exit(0);
            }
        }
    }
}
