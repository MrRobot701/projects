package chapter12.thirdProg.finalVersion;

import javax.sound.midi.ControllerEventListener;
import javax.sound.midi.ShortMessage;
import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class DrawPanel extends JPanel implements ControllerEventListener {

    private boolean msg = false;

    @Override
    public void controlChange(ShortMessage event) {
        msg = true;
        repaint();
    }

    @Override
    public void paintComponent(Graphics graphics) {
        if (msg) {
            Random random = new Random();

            int r = random.nextInt(256);
            int g = random.nextInt(256);
            int b = random.nextInt(256);
            graphics.setColor(new Color(r, g, b));

            int height = random.nextInt(120) + 10;
            int width = random.nextInt(120) + 10;
            int x = random.nextInt(40) + 10;
            int y = random.nextInt(40) + 10;
            graphics.fillRect(x, y, width, height);
            msg = false;
        }
    }
}
