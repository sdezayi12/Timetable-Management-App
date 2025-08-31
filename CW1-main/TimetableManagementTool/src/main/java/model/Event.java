package model;

import java.util.Objects;

public class Event {
    private String title;
    private String startTime;
    private String endTime;
    private String location;
    private String notes;
    private String attendees;
    private boolean attended;
    private boolean hasReminder;
    private String reminderTime;  

    public Event(String title, String startTime, String endTime, String location, String notes, String attendees, boolean attended, boolean hasReminder, String reminderTime) {
        this.title = title;
        this.startTime = startTime;
        this.endTime = endTime;
        this.location = location;
        this.notes = notes;
        this.attendees = attendees;
        this.attended = attended;
        this.hasReminder = hasReminder;
        this.reminderTime = reminderTime; 
    }

    public Event(String title, String startTime, String endTime, String location, String notes, String attendees, boolean attended) {
        this.title = title;
        this.startTime = startTime;
        this.endTime = endTime;
        this.location = location;
        this.notes = notes;
        this.attendees = attendees;
        this.attended = attended;
    }

    public String getReminderTime() {
        return reminderTime;
    }

    public void setReminderTime(String reminderTime) {
        this.reminderTime = reminderTime;
    }

    public boolean isHasReminder() {
        return hasReminder;
    }

    public void setHasReminder(boolean hasReminder) {
        this.hasReminder = hasReminder;
    }

    public String getTitle() { 
    	return title; 
    }
    
    public void setTitle(String title) { 
    	this.title = title; 
    }

    public String getStartTime() {
    	return startTime; 
    }
    
    public void setStartTime(String startTime) {
    	this.startTime = startTime;
    }

    public String getEndTime() {
    	return endTime; 
    }
    
    public void setEndTime(String endTime) {
    	this.endTime = endTime; 
    }

    public String getLocation() { 
    	return location; 
    }
    
    public void setLocation(String location) {
    	this.location = location; 
    }

    public String getNotes() { 
    	return notes; 
    }
    
    public void setNotes(String notes) {
    	this.notes = notes; 
    }

    public String getAttendees() {
    	return attendees; 
    }
    
    public void setAttendees(String attendees) {
    	this.attendees = attendees; 
    }

    public boolean isAttended() { 
    	return attended; 
    }
    
    public void setAttended(boolean attended) {
    	this.attended = attended; 
    }

    public String toCSV() {
        return String.join(",", title, startTime, endTime, location, notes, attendees, Boolean.toString(attended), Boolean.toString(hasReminder), reminderTime);
    }

    // Parse CSV line into an Event object
    public static Event fromCSV(String csvLine) {
    	// Allow empty fields
        String[] parts = csvLine.split(",", -1); 
        boolean attended = parts.length > 6 && Boolean.parseBoolean(parts[6]);
        boolean hasReminder = parts.length > 7 && Boolean.parseBoolean(parts[7]);
        // Assuming reminderTime is optional
        String reminderTime = parts.length > 8 ? parts[8] : ""; 
        return new Event(parts[0], parts[1], parts[2], parts[3], parts[4], parts[5], attended, hasReminder, reminderTime);
    }

    // Override equals to compare based on title
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Event event = (Event) o;
        return Objects.equals(title, event.title);
    }

    // Override hashCode based on title
    @Override
    public int hashCode() {
        return Objects.hash(title);
   }
}