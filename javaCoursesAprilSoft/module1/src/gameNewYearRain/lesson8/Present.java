package gameNewYearRain.lesson8;

import javax.swing.*;
import java.awt.*;

import static gameNewYearRain.lesson8.GamePanel.FPS;

public class Present {
    private Image image;
    public int x, y;
    public boolean isActive;
    private Timer presentAnimation;
    private int presentSpeed;
    public int size;
    private int areaWidth;
    private int areaHeight;

    public Present(Image image, int areaWidth, int areaHeight, int presentSpeed, int size) {
        presentAnimation = new Timer(1000/10, e -> {
            moveDown();
        });
        this.image = image;
        this.presentSpeed = presentSpeed;
        this.size = size;
        this.areaHeight = areaHeight;
        this.areaWidth = areaWidth;
    }

    public void start() {
        y = 0;
        x = (int)(Math.random()*areaWidth);
        isActive = true;
        presentAnimation.start();
    }

    public void draw(Graphics graphics) {
        if (isActive) {
            graphics.drawImage(image, x, y, size, size, null);
        }
    }

    private void moveDown() {
        if (isActive) {
            y+=presentSpeed;
        }

        if (y + size >= areaHeight) {
            presentAnimation.stop();
        }
    }
}
