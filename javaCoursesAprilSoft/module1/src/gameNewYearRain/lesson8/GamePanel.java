package gameNewYearRain.lesson8;

import javax.imageio.ImageIO;
import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.io.File;
import java.io.IOException;
import java.net.URL;

public class GamePanel extends JPanel {

    public final static int FPS = 120;
    private Image hatImage;
    private Image background;
    private Image gameOver;
    public int x = 400;
    private int hatSize = 100;
    public int direction;
    private int hatSpeed = 5;
    private int screenWidth;
    private int screenHeight;
    private int lvl;

    private Timer fpsManager;

    private Present[] presents;

    public GamePanel(int hatSize, int hatSpeed, int screenWidth, int screenHeight, int lvl) {
        this.hatSize = hatSize;
        this.hatSpeed = hatSpeed;
        this.screenWidth = screenWidth;
        this.screenHeight = screenHeight;
        this.lvl = lvl;

        initiatePresents();
        loadResources();
        setFrameRate(FPS);

        addKeyListener(new MyKeyListener());
        setFocusable(true);
    }

    private void initiatePresents() {
        presents = new Present[lvl];
        for (int i = 0; i < lvl; i++) {
            try {
                URL url = getClass().getResource("/lesson6/p" + i +".png");
                System.out.println(url.getPath());
                Image image = ImageIO.read(url);
                //int speed = (int)(Math.random()*lvl + 1);
                presents[i] = new Present(image, screenWidth, screenHeight - hatSize, i + 1, 50);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }

    private void drawPresents(Graphics graphics) {
        for (int i = 0; i < lvl; i++) {
            presents[i].draw(graphics);
            if (presents[i].isActive) {
                if (presents[i].y + presents[i].size >= screenHeight - hatSize) {
                    int xHatCenter = this.x + this.hatSize/2;
                    int xPresentCenter = presents[i].x + presents[i].size/2;
                    if (Math.abs(xPresentCenter - xHatCenter) > (hatSize + presents[i].size)/2) {
                        graphics.drawImage(gameOver, 0, 0, screenWidth, screenHeight, null);
                        fpsManager.stop();
                        break;
                    } else {
                        presents[i].isActive = false;
                    }
                }
            }
        }
    }

    private void updatePresents() {
        int count = 0;
        for (int i = 0; i < lvl; i++) {
            if (!presents[i].isActive ) {
                if (count < lvl) {
                    presents[i].start();
                    break;
                }
            }
            count++;
        }
    }

    private void loadResources() {
        try {
            String path = "C:\\Users\\andre\\IdeaProjects\\javaCoursesAprilSoft\\out\\production\\module1\\gameNewYearRain\\images\\";
            hatImage = ImageIO.read(new File(path + "hat.png"));
            background = ImageIO.read(new File(path + "background.jpg"));
            gameOver = ImageIO.read(new File(path + "gameOver.jpg"));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void setFrameRate(int frameRate) {
        fpsManager = new Timer(1000 / frameRate, e -> {
            updatePresents();
            x += direction*hatSpeed;
            repaint();
        });
        fpsManager.start();
    }

    @Override
    public void paintComponent(Graphics graphics) {
        super.paintComponent(graphics);
        graphics.drawImage(background, 0, 0, getWidth(), getHeight(), null);
        graphics.drawImage(hatImage, x, getHeight() - hatSize, hatSize, hatSize, null);
        drawPresents(graphics);
    }

    private class MyKeyListener implements KeyListener {
        @Override
        public void keyTyped(KeyEvent e) {

        }

        @Override
        public void keyPressed(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_ESCAPE) System.exit(0);
            else if (key == KeyEvent.VK_LEFT) direction = -1;
            else if (key == KeyEvent.VK_RIGHT) direction = 1;
        }

        @Override
        public void keyReleased(KeyEvent e) {
            int key = e.getKeyCode();
            if (key == KeyEvent.VK_LEFT) direction = 0;
            else if (key == KeyEvent.VK_RIGHT) direction = 0;
        }
    }
}
