package graphics.geometry2D;

import javax.swing.*;
import java.awt.*;

public class Geometry2D extends JPanel {
    private  Graphics graphics;

    public Geometry2D() {

    }

    public void setGraphics(Graphics graphics) {
        this.graphics = graphics;
    }

    public void setColor(Color color) {
        graphics.setColor(color);
    }

    public void drawPixel(int x, int y) {
        graphics.drawLine(x, y, x, y);
    }

    public void drawLine(int x1, int y1, int x2, int y2) {
        int dy = y2 - y1;
        int dx = x2 - x1;
        if (Math.abs(dy) <= Math.abs(dx)) {
            double k = ((double)dy)/dx;
            if (Double.isNaN(k)) {
                return;
            }
            int y;
            for (int x = x1; Math.abs(x2 - x) > 0; x += Math.signum(dx)) {
                y = (int)Math.round(k*(x - x1) + y1);
                drawPixel(x, y);
            }
        } else {
            double k = ((double)dx/dy);
            int x;
            for (int y = y1; Math.abs(y2 - y) > 0; y += Math.signum(dy)) {
                x = (int)Math.round(k*(y - y1) + x1);
                drawPixel(x, y);
            }
        }
    }

    public void drawLine(Point start, Point end) {
        drawLine(start.x, start.y, end.x, end.y);
        //graphics.drawLine(start.x, start.y, end.x, end.y);
    }

    public void drawTriangle(int x1, int y1, int x2, int y2, int x3, int y3) {
        Point[] points = {new Point(x1, y1), new Point(x2, y2), new Point(x3, y3)};
        drawPolygon(points);
    }

    public void drawRectangle(int x, int y, int width, int height) {
        Point[] points = new Point[4];
        points[0] = new Point(x, y);
        points[1] = new Point(x + width, y);
        points[2] = new Point(x + width, y + height);
        points[3] = new Point(x, y + height);
        drawPolygon(points);
    }

    public void drawPolygon(Point... points) {
        for (int i = 0; i < points.length - 1; i++) {
            Point startPoint = points[i];
            Point endPoint = points[i + 1];
            drawLine(startPoint, endPoint);
        }
        drawLine(points[points.length - 1], points[0]);
    }

    @Override
    public void paintComponent(Graphics graphics) {

    }
}
