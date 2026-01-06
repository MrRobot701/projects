package gui;

import graphics.geometry2D.Geometry2D;

import javax.swing.*;
import java.awt.*;

public class MyPanel extends JPanel {

    public Geometry2D geometry2D;

    public MyPanel() {
        this.geometry2D = new Geometry2D();
    }

    @Override
    public void paintComponent(Graphics graphics) {
        geometry2D.setGraphics(graphics);
        geometry2D.setColor(Color.RED);

        geometry2D.drawLine(400, 40, 400, 40);
        geometry2D.drawPixel(100, 100);

        geometry2D.drawTriangle(50, 50, 150, 150, 10, 60);
        geometry2D.drawRectangle(100, 100, 200, 300);

        /*geometry2D.drawPolygon(new Point(20, 25), new Point(120, 35), new Point(60, 125),
                new Point(30, 25), new Point(200, 105), new Point(42, 15));*/
    }
}
