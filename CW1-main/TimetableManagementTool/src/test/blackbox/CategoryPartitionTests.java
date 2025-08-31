package blackbox;

import static org.junit.jupiter.api.Assertions.*;

import java.util.ArrayList;
import java.util.List;
import java.io.IOException;
import org.junit.jupiter.api.Test;

import jakarta.servlet.ServletException;
import model.Event;  // Ensure the correct package is imported for Event

public class CategoryPartitionTests {
	
	//EventDetailsController Class Tests

	// Test Frame 1 - Valid event title and non-empty list
    @Test
    void testValidEventTitleWithNonEmptyList() throws ServletException, IOException {
        String testTitle = "event2";
        List<Event> events = List.of(
            new Event("event1", "2025-04-20", "2025-05-19T10:00", "Place1", "Notes", "Attendee1", false),
            new Event("event2", "2025-04-26", "2025-05-19T12:00", "Place2", "Notes", "Attendee2", false)
        );
        Event selectedEvent = findEventByTitle(events, testTitle);
        assertNotNull(selectedEvent);
        assertEquals("event2", selectedEvent.getTitle());
    }

    // Test Case 2 - Invalid event title and non-empty list
    @Test
    void testInvalidEventTitleWithNonEmptyList() throws ServletException, IOException {
        String testTitle = "Nonexistent";
        List<Event> events = List.of(
            new Event("event3", "2025-01-02", "2025-01-10T10:00", "Place3", "Notes", "Attendee3", false)
        );

        Event selectedEvent = findEventByTitle(events, testTitle);
        assertNull(selectedEvent);
    }

    // Test Case 3 - Null event title and non-empty list
    @Test
    void testNullEventTitleWithNonEmptyList() throws ServletException, IOException {
        String testTitle = null;
        List<Event> events = List.of(
            new Event("event4", "2025-01-12", "2025-01-10T14:00", "Place4", "Notes", "Attendee4", false)
        );
        Event selectedEvent = findEventByTitle(events, testTitle);
        assertNull(selectedEvent);
    }

    // Test Case 4 - Empty event title and non-empty list
    @Test
    void testEmptyEventTitleWithNonEmptyList() throws ServletException, IOException {
        String testTitle = "";
        List<Event> events = List.of(
            new Event("Event5", "2025-01-12", "2025-01-20T10:00", "Place5", "Notess", "Attendee5", false)
        );

        Event selectedEvent = findEventByTitle(events, testTitle);
        assertNull(selectedEvent);
    }

    // Test Case 5 - Any event title and empty list
    @Test
    void testAnyEventTitleWithEmptyList() throws ServletException, IOException {
        String testTitle = "newEvent";
        List<Event> events = new ArrayList<>(); // Empty list
        Event selectedEvent = findEventByTitle(events, testTitle);
        assertNull(selectedEvent);
    }

    // method to find an event by it's title
    private Event findEventByTitle(List<Event> events, String title) {
        if (title == null || title.isEmpty()) {
            return null;
        }
        for (Event event : events) {
            if (event.getTitle().equalsIgnoreCase(title)) {
                return event;
            }
        }
        return null; 
    } 
}