package chapter12.firstProg;

import javax.swing.*;
import java.awt.*;
import java.net.URL;

public class MyPanel extends JPanel {
    Image image;

    public MyPanel() {
        URL imageURL = getClass().getResource("/img/pokemon.jpg");
        image = new ImageIcon(imageURL).getImage();
    }

    @Override
    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        graphics.drawImage(image, 10, 20, this);
    }
}
