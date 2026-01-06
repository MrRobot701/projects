package lesson6;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

public class MyFrameBlocker extends JFrame{

    private Robot robot;
    private Timer timer;
    private int count;
    private Frame frameBlocker;

    public MyFrameBlocker() {
        try {
            robot = new Robot();
        } catch (AWTException e) {
            e.printStackTrace();
        }

        timer = new Timer(5000, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                takeScreenShot();
            }
        });
        timer.start();

        setDefaultCloseOperation(JFrame.HIDE_ON_CLOSE);
        setVisible(true);
        setVisible(false);
    }

    private void takeScreenShot() {
        count++;
        Dimension dimension = Toolkit.getDefaultToolkit().getScreenSize();
        int width = dimension.width;
        int height = dimension.height;
        try {
            BufferedImage image = robot.createScreenCapture(new Rectangle(0, 0, width, height));
            ImageIO.write(image, "PNG", new File("module2/screenShots/img" + count + ".png"));
        } catch (IOException e) {
            e.printStackTrace();
        }
        if (count == 3) {
            timer.stop();
            frameBlocker = new Frame();
            frameBlocker.setResizable(false);
            frameBlocker.setBounds(0,0, width, height);
            frameBlocker.setBackground(Color.RED);
            frameBlocker.setAlwaysOnTop(true);
            frameBlocker.setUndecorated(true);
            frameBlocker.setOpacity(0.5f);
            frameBlocker.addWindowListener(new WindowAdapter() {
                @Override
                public void windowIconified(WindowEvent e) {
                    frameBlocker.setExtendedState(Frame.MAXIMIZED_BOTH);
                }
            });
            frameBlocker.setVisible(true);

            /*timer = new Timer(10, new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    frameBlocker.toFront();
                }
            });
            timer.start();*/
        }
    }
}
