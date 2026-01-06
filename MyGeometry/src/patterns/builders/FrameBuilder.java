package patterns.builders;

public interface FrameBuilder {

    void reset();
    void setTitle(String title);
    void setSize(int width, int height);
    void setLocation(int x, int y);
    void setVisible(Boolean isVisible);
}
