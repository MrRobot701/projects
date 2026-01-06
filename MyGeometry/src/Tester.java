import graphics.geometry2D.Geometry2D;
import gui.MyPanel;
import patterns.builders.DefaultFrameBuilder;
import patterns.builders.Director;

import javax.swing.*;

public class Tester {

    public JFrame frame;

    public static void main(String[] args) {
        Tester tester = new Tester();
        tester.startTest();
    }

    public void startTest() {
        buildFrame();
        MyPanel panel = new MyPanel();
        frame.getContentPane().add(panel);
        frame.setVisible(true);
    }

    public void buildFrame() {
        DefaultFrameBuilder frameBuilder = new DefaultFrameBuilder();

        Director director = new Director();
        director.setBuilder(frameBuilder);
        director.constructGeometryFrame();

        frame = frameBuilder.getFrame();
    }
}
