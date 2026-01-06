package patterns.builders;

import javax.swing.*;

public class DefaultFrameBuilder implements FrameBuilder {
    private JFrame frame;

    public DefaultFrameBuilder() {
        reset();
    }

    @Override
    public void reset() {
        this.frame = new JFrame();
        this.frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }

    @Override
    public void setTitle(String title) {
        this.frame.setTitle(title);
    }

    @Override
    public void setSize(int width, int height) {
        this.frame.setSize(width, height);
    }

    @Override
    public void setLocation(int x, int y) {
        this.frame.setLocation(x, y);
    }

    @Override
    public void setVisible(Boolean isVisible) {
        this.frame.setVisible(isVisible);
    }

    public JFrame getFrame() {
        JFrame result = this.frame;
        reset();
        return result;
    }
}
