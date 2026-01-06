package taskTwo;

import java.util.Calendar;

public class Appointment implements Comparable<Appointment>{
    private final Calendar timeStart;
    private final Calendar timeEnd;
    private final String[] participants;
    private static final int MAX_NAME_LENGTH = 20;

    public Appointment(Calendar date, byte duration, String[] participants) {
        this.timeStart = date;
        this.timeEnd = Calendar.getInstance();
        timeEnd.setTime(date.getTime());
        timeEnd.add(Calendar.MINUTE, duration);
        this.participants = participants;
    }

    public Calendar getTimeStart() {
        return timeStart;
    }

    public Calendar getTimeEnd() {
        return timeEnd;
    }

    public String[] getParticipants() {
        return participants;
    }

    public String getParticipantsAsString() {
        int capacity = participants.length * (MAX_NAME_LENGTH + 1) - 1;
        StringBuilder names = new StringBuilder(capacity);
        for (int i = 0; i < participants.length; i++) {
            names.append(participants[i]);
            if (i < participants.length - 1) {
                names.append(" ");
            }
        }
        return names.toString();
    }

    public byte getDurationInMinutes() {
        return (byte)((timeEnd.getTimeInMillis() - timeStart.getTimeInMillis())/(1000*60));
    }

    @Override
    public int compareTo(Appointment o) {
        return this.timeStart.compareTo(o.timeStart);
    }
}
