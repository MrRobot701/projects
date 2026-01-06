package taskTwo;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Arrays;
import java.util.Calendar;

public class UI {

    public static final String APPOINT_COMMAND = "APPOINT";
    public static final String PRINT_COMMAND = "PRINT";

    private AppointmentSystem system;

    public void setSystem(AppointmentSystem system) {
        this.system = system;
    }

    public void start() {
        int commandsNumber = Integer.parseInt(takeUserInput());
        for (int i = 0; i < commandsNumber; i++) {
            String message = parse(takeUserInput());
            if (message != null) {
                System.out.println(message);
            }
        }
    }

    public String parse(String command) {
        String[] commands = command.split("\s");
        String message = null;
        if (commands[0].equalsIgnoreCase(APPOINT_COMMAND)) {
            Calendar dateAndTime = getDateAndTime(commands);
            byte duration = Byte.parseByte(commands[3]);
            int size = Integer.parseInt(commands[4]);
            String[] participants = new String[size];
            System.arraycopy(commands, 5, participants, 0, participants.length);

            message = system.appoint(new Appointment(dateAndTime, duration, participants));
        } else if (commands[0].equalsIgnoreCase(PRINT_COMMAND)) {
            short day = Short.parseShort(commands[1]);
            String name = commands[2];
            message = system.print(day, name);
        }
        return message;
    }

    public String takeUserInput() {
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        String command = null;
        try {
            command = reader.readLine();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return command;
    }

    private Calendar getDateAndTime(String[] commands) {
        Calendar dateAndTime = Calendar.getInstance();
        dateAndTime.clear();
        int day = Integer.parseInt(commands[1]);
        dateAndTime.set(Calendar.DATE, day);
        int[] time = Arrays.stream(commands[2].split(":")).mapToInt(Integer::parseInt).toArray();
        dateAndTime.set(Calendar.HOUR_OF_DAY, time[0]);
        dateAndTime.set(Calendar.MINUTE, time[1]);
        return dateAndTime;
    }
}
