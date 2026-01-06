package gameNewYearRain.lesson8;

import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    public static final int SCREEN_WIDTH = Toolkit.getDefaultToolkit().getScreenSize().width;
    public static final int SCREEN_HEIGHT = Toolkit.getDefaultToolkit().getScreenSize().height;

    public GameFrame() {
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setTitle("New Year Rain");
        setSize(SCREEN_WIDTH/2, SCREEN_HEIGHT/2);
        int x = (SCREEN_WIDTH - getWidth())/2;
        int y = (SCREEN_HEIGHT - getHeight())/2;
        setLocation(x, y);

        GamePanel gamePanel = new GamePanel(100, 5, getWidth(), getHeight(), 3);
        getContentPane().add(gamePanel);

        setVisible(true);
    }

}
