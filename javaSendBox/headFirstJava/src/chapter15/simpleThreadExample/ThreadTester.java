package chapter15.simpleThreadExample;

import javax.swing.*;
import java.util.Calendar;

public class ThreadTester {
    public static void main(String[] args) {
        Thread thread = new Thread(new MyRunnable());
        Thread thread1 = new Thread(() -> {
            Timer timer = new Timer(1000, e -> {
                Calendar calendar = Calendar.getInstance();
                System.out.println(calendar.getTime());
            });
            timer.start();
        });
        thread.start();
        thread1.start();
        System.out.println("Hello from main thread");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
