package lesson6;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.IOException;
import java.net.URL;

public class ImageExample extends JPanel {

    private Image image;
    private int x = 0;

    public ImageExample() {
        URL url = getClass().getResource("\\p0.png");
        try {
            image = ImageIO.read(url);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        JFrame frame = new JFrame("Image Example");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(500, 500);
        ImageExample imageExample = new ImageExample();
        frame.getContentPane().add(imageExample);

        Timer timer = new Timer(50, new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                imageExample.x++;
                imageExample.repaint();
            }
        });
        timer.start();
        frame.setVisible(true);
    }

    @Override
    public void paintComponent(Graphics g) {
        g.drawImage(image, x, 10, null);
    }
}
