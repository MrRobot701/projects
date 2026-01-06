package taskTwo;

public class Main {
    public static void main(String[] args) {
        UI cli = new UI();
        cli.setSystem(new AppointmentSystem());
        cli.start();
    }
}
