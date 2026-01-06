package patterns.builders;

import graphics.geometry2D.Geometry2D;

import javax.swing.*;
import java.awt.*;

public class Director {
    private FrameBuilder builder;

    public static final int WINDOW_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().width;
    public static final int WINDOW_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().height;

    public void setBuilder(FrameBuilder builder) {
        this.builder = builder;
    }

    public void constructGeometryFrame() {
        builder.setTitle("Geometry");

        int width = WINDOW_WIDTH/2;
        int height = WINDOW_HEIGHT/2;
        builder.setSize(width, height);

        int frame_x = (WINDOW_WIDTH - width)/2;
        int frame_y = (WINDOW_HEIGHT - height)/2;
        builder.setLocation(frame_x, frame_y);
    }
}
