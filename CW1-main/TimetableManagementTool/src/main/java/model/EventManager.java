package model;

import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
import jakarta.servlet.ServletContext;

public class EventManager {
	
	// List to manage events and reminders locally
    private List<Event> events = new ArrayList<>(); 
    private static List<Reminder> reminders = new ArrayList<>(); 
    
    public EventManager() {
        events = new ArrayList<>(); 
    }

    public static String getCsvFilePath(ServletContext context) {
        if (context == null) {
            return System.getProperty("user.dir") + "/events.csv";
        }
        
        return context.getRealPath("/WEB-INF/events.csv");
    }

    public static void saveEvent(Event event, ServletContext string) throws IOException {
        String filePath = getCsvFilePath(string);
        
        // Ensure the file exists before writing
        File file = new File(filePath);
        if (!file.exists()) {
            file.getParentFile().mkdirs();
            file.createNewFile();
        }
        
        try (FileWriter writer = new FileWriter(file, true)) {
            writer.write(event.toCSV() + "\n");
        }
        
    }

    public static List<Event> loadEvents(ServletContext context) throws IOException {
        String filePath = getCsvFilePath(context);
        // Initialise the list to avoid null
        List<Event> events = new ArrayList<>();  

        File file = new File(filePath);
        
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                String line;
                while ((line = reader.readLine()) != null) {
                    events.add(Event.fromCSV(line));  
                }
            }
        }
        return events;  
    }

    public static void saveEvents(ServletContext context, List<Event> events) throws IOException {
        String filePath = getCsvFilePath(context);
        File file = new File(filePath);

        // Ensure the parent directory exists, 
        if (file.getParentFile() != null && !file.getParentFile().exists()) {
            file.getParentFile().mkdirs();
        }
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Event event : events) {
                writer.write(event.toCSV());
                writer.newLine();
            }
        }
    }
    
    public static void saveEvents(String filePath, List<Event> events) throws IOException {
        if (events == null || events.isEmpty()) {
            throw new IllegalArgumentException("Event list cannot be null or empty");
        }

        File file = new File(filePath);

        if (file.getParentFile() != null && !file.getParentFile().exists()) {
        	// Create the necessary directories
            file.getParentFile().mkdirs();  
        }

        if (!file.exists()) {
            file.createNewFile();
        }

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            for (Event event : events) {
                writer.write(event.toCSV());  
                writer.newLine();  
            }
        } catch (IOException e) {
            throw new IOException("Failed to write events to file", e);
        }
    }

    // Add an event to the list
    public void addEvent(Event event) {
        if (events == null) {
            events = new ArrayList<>();
        }
        events.add(event);
    }

    public boolean deleteEvent(String eventTitle) {
        if (eventTitle == null || eventTitle.isEmpty()) {
            return false;
        }
        return events.removeIf(event -> event.getTitle() != null && event.getTitle().equals(eventTitle));
    }

    public List<Event> getEvents() {
        return events;
    }

    // Updates the attendance status for a specific event
    public static void updateAttendance(ServletContext context, String eventTitle, boolean attended) throws IOException {
        List<Event> events = loadEvents(context);
        for (Event event : events) {
            if (event.getTitle().equalsIgnoreCase(eventTitle)) {
                event.setAttended(attended);
                break; 
            }
        }
        saveEvents(context, events);
    }

    // Add a new reminder
    public static void addReminder(Event event, LocalDateTime reminderTime) {
        Reminder reminder = new Reminder(event, reminderTime);        reminders.add(reminder);
        System.out.println("Adding reminder for event: " + event.getTitle() + " at " + reminderTime);
        reminders.add(new Reminder(event, reminderTime));
    }

    // Check for due reminders
    public static void checkReminders() {
        LocalDateTime now = LocalDateTime.now();
        List<Reminder> triggeredReminders = new ArrayList<>();

        for (Reminder reminder : reminders) {
            if (reminder.getReminderTime().isBefore(now)) {
                System.out.println("Reminder: " + reminder.getEvent().getTitle() + " is approaching at " + reminder.getReminderTime());
                triggeredReminders.add(reminder);
            }
        }
        reminders.removeAll(triggeredReminders); 
    }
    

    public static List<Reminder> getReminders() {
        return reminders;
    }

	public static void saveEvent(Event event, String string) {
		
	}

	public static List<Event> loadEvents(String string) {
		return null;
	}
}