package model;

import java.time.LocalDateTime;

public class Reminder {

    private Event event;
    private LocalDateTime reminderTime;

    public Reminder(Event event, LocalDateTime reminderTime) {
        this.event = event;
        this.reminderTime = reminderTime;
    }

    public Event getEvent() {
        return event;
    }

    public LocalDateTime getReminderTime() {
        return reminderTime;
    }
}