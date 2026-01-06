package taskTwo;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.List;

public class AppointmentSystem {

    private final List<Appointment> appointments;
    private static final String STATUS_OK = "OK";
    private static final String STATUS_FAIL = "FAIL";

    public AppointmentSystem() {
        this.appointments = new ArrayList<>();
    }

    public String appoint(Appointment appointment) {
        String message = checkAppointment(appointment);
        if (message.isEmpty()) {
            message = STATUS_OK;
            this.appointments.add(appointment);
            Collections.sort(this.appointments);
        } else {
            message = STATUS_FAIL + "\n" + message;
        }
        return message;
    }

    public String print(short day, String name) {
        StringBuilder records = new StringBuilder();
        boolean isFirstRecord = true;
        for (int i = 0; i < appointments.size(); i++) {
            Appointment appointment = appointments.get(i);
            short appointmentDay = (short) appointment.getTimeStart().get(Calendar.DAY_OF_MONTH);
            String namesRecord = appointments.get(i).getParticipantsAsString();
            if (appointmentDay == day && namesRecord.contains(name)) {
                if (!isFirstRecord) {
                    records.append("\n");
                } else {
                    isFirstRecord = false;
                }
                SimpleDateFormat dateFormat = new SimpleDateFormat("HH:mm");
                String time = dateFormat.format(appointment.getTimeStart().getTime());
                records.append(time)
                        .append(" ")
                        .append(appointment.getDurationInMinutes())
                        .append(" ")
                        .append(namesRecord);
            }
        }
        return records.toString();
    }

    private String checkAppointment(Appointment appointment) {
        StringBuilder busyParticipants = new StringBuilder();
        for (String name: appointment.getParticipants()) {
            if (isBusy(name, appointment.getTimeStart())) {
                busyParticipants.append(name).append("\s");
            }
        }
        return busyParticipants.toString().trim();
    }

    private boolean isBusy(String name, Calendar nextMeetingStart) {
        for (Appointment appointment: appointments) {
            if (appointment.getParticipantsAsString().contains(name)) {
                boolean isOverlapping = nextMeetingStart.after(appointment.getTimeStart()) &&
                        nextMeetingStart.before(appointment.getTimeEnd());
                if (isOverlapping) {
                    return true;
                }
            }
        }
        return false;
    }
}
