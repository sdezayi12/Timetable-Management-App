package blackbox;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import model.Event;
import model.EventManager;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class RandomTests {

    @Test
    public void testRandomisedDeleteEvent() {
        EventManager eventManager = new EventManager();
        Random random = new Random();

     // Randomly generate 10 events 
        for (int i = 0; i < 10; i++) {
            String title = "Event" + i;
            
            int day = random.nextInt(30) + 1; 
            String startTime = "2024-12-" + day + " 11:00";
            String endTime = "2024-12-" + day + " 12:00"; 
            
            String location = "Location" + i;
            String notes = "Notes" + i;
            String attendees = "Attendees" + i;

            Event event = new Event(title, startTime, endTime, location, notes, attendees, false, false, null);
            eventManager.addEvent(event);
        }

        // Pick a random event from the added ones
        String existingTitle = "Event" + random.nextInt(10);
        boolean deleteExisting = eventManager.deleteEvent(existingTitle);
        assertTrue(deleteExisting, "Deleting an existing event should succeed.");

        String nonExistentTitle = "NonExistentEvent";
        boolean deleteNonExistent = eventManager.deleteEvent(nonExistentTitle);
        assertFalse(deleteNonExistent, "Deleting a non-existent event should fail.");

        boolean deleteNullTitle = eventManager.deleteEvent(null);
        assertFalse(deleteNullTitle, "Deleting with a null title should fail.");

        boolean deleteEmptyTitle = eventManager.deleteEvent("");
        assertFalse(deleteEmptyTitle, "Deleting with an empty title should fail.");
    }
    
    @Test
    public void testEventCreation() {
        // Create an Event with reminderTime "15" 
        Event event = new Event("Meeting", "2025-01-14T10:00", "2025-01-14T11:00", "Room 101", "Discuss project", "John, Jane", false, true, "15");
        assertNotNull(event);
        assertEquals("Meeting", event.getTitle());
        assertEquals("2025-01-14T10:00", event.getStartTime());
        assertEquals("15", event.getReminderTime());
    }

    @Test
    public void testEventEmptyReminder() {
        // Create an Event with no reminder 
        Event event = new Event("Meeting", "2025-01-14T10:00", "2025-01-14T11:00", "Room 101", "Discuss project", "John, Jane", false, false, null);
        assertNull(event.getReminderTime());
    }


    @Test
    public void testSaveEvents() throws Exception {
        // Create event with valid reminder time
        Event event = new Event("Test Event", "2025-01-14T12:00", "2025-01-14T13:00", "Room 102", "Test description", "Alice", false, true, "10");

        List<Event> events = new ArrayList<>();
        events.add(event);

        File tempFile = File.createTempFile("events_test", ".csv"); 
        tempFile.deleteOnExit(); 

        EventManager.saveEvents(tempFile.getAbsolutePath(), events);

        System.out.println("File saved to: " + tempFile.getAbsolutePath());
        assertTrue(tempFile.exists(), "The temp file should exist after saving");

        String fileContent = new String(Files.readAllBytes(Paths.get(tempFile.getAbsolutePath())));
        System.out.println("File Content: " + fileContent);
        assertTrue(fileContent.contains("Test Event"), "The event should be saved to the file");
    }
    
    @Test
    public void testLoadEvents() throws Exception {
        String filePath = "events_test.csv"; 

        File file = new File(filePath);
        if (!file.exists()) {
            file.createNewFile(); 
        }

        Event testEvent = new Event("Test Event", "2025-01-14T12:00", "2025-01-14T13:00", "Room 102", "Test description", "Alice", false, true, "10");
        List<Event> eventsToSave = new ArrayList<>();
        eventsToSave.add(testEvent);
        EventManager.saveEvents(filePath, eventsToSave); 

        // Check if the file is there and has data
        System.out.println("File exists: " + file.exists());
        System.out.println("File length: " + file.length());

        List<Event> events = EventManager.loadEvents(filePath);

        // Print loaded events
        if (events == null) {
            System.out.println("Loaded events are null.");
        } else {
            System.out.println("Loaded events size: " + events.size());
        }

        assertNotNull(events, "Loaded events should not be null");

        assertTrue(events.size() > 0, "Loaded events should contain at least one event");
    }
}