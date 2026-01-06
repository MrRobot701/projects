package chapter15.simpleThreadExample;

public class MyRunnable implements Runnable {

    @Override
    public void run() {
        System.out.println("Hello from another thread");
    }

    public void go() {
        doMore();
    }

    public void doMore() {
        System.out.println("Hello from another thread");
    }
}
