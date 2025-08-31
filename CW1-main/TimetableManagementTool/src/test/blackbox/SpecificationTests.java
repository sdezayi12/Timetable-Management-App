package blackbox;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterRegistration;
import jakarta.servlet.FilterRegistration.Dynamic;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.Servlet;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;
import jakarta.servlet.SessionCookieConfig;
import jakarta.servlet.SessionTrackingMode;
import jakarta.servlet.descriptor.JspConfigDescriptor;

import model.Event;
import model.EventManager;
import model.TaskManager;

import java.io.*;
import java.nio.file.*;

import java.net.MalformedURLException;
import java.net.URL;

import java.util.Enumeration;
import java.util.EventListener;
import java.util.List;
import java.util.Map;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.Random;
import model.Event;
import model.EventManager;
public class SpecificationTests {

	// ServletContext operations without web server environment
	private TestServletContext testContext;
	private String tempDir;
	private String csvPath;

	private class TestServletContext implements ServletContext {
		private final String csvPath;

		public TestServletContext(String csvPath) {
			this.csvPath = csvPath;
		}

		@Override
		public String getRealPath(String path) {
			return csvPath;
		}

		// ServletContext auto implementation methods
		@Override
		public Dynamic addFilter(String arg0, String arg1) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Dynamic addFilter(String arg0, Filter arg1) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Dynamic addFilter(String arg0, Class<? extends Filter> arg1) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public jakarta.servlet.ServletRegistration.Dynamic addJspFile(String arg0, String arg1) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public void addListener(String arg0) {
			// TODO Auto-generated method stub

		}

		@Override
		public <T extends EventListener> void addListener(T arg0) {
			// TODO Auto-generated method stub

		}

		@Override
		public void addListener(Class<? extends EventListener> arg0) {
			// TODO Auto-generated method stub

		}

		@Override
		public jakarta.servlet.ServletRegistration.Dynamic addServlet(String arg0, String arg1) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public jakarta.servlet.ServletRegistration.Dynamic addServlet(String arg0, Servlet arg1) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public jakarta.servlet.ServletRegistration.Dynamic addServlet(String arg0, Class<? extends Servlet> arg1) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public <T extends Filter> T createFilter(Class<T> arg0) throws ServletException {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public <T extends EventListener> T createListener(Class<T> arg0) throws ServletException {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public <T extends Servlet> T createServlet(Class<T> arg0) throws ServletException {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public void declareRoles(String... arg0) {
			// TODO Auto-generated method stub

		}

		@Override
		public Object getAttribute(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Enumeration<String> getAttributeNames() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public ClassLoader getClassLoader() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public ServletContext getContext(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public String getContextPath() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Set<SessionTrackingMode> getDefaultSessionTrackingModes() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public int getEffectiveMajorVersion() {
			// TODO Auto-generated method stub
			return 0;
		}

		@Override
		public int getEffectiveMinorVersion() {
			// TODO Auto-generated method stub
			return 0;
		}

		@Override
		public Set<SessionTrackingMode> getEffectiveSessionTrackingModes() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public FilterRegistration getFilterRegistration(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Map<String, ? extends FilterRegistration> getFilterRegistrations() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public String getInitParameter(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Enumeration<String> getInitParameterNames() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public JspConfigDescriptor getJspConfigDescriptor() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public int getMajorVersion() {
			// TODO Auto-generated method stub
			return 0;
		}

		@Override
		public String getMimeType(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public int getMinorVersion() {
			// TODO Auto-generated method stub
			return 0;
		}

		@Override
		public RequestDispatcher getNamedDispatcher(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public String getRequestCharacterEncoding() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public RequestDispatcher getRequestDispatcher(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public URL getResource(String arg0) throws MalformedURLException {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public InputStream getResourceAsStream(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Set<String> getResourcePaths(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public String getResponseCharacterEncoding() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public String getServerInfo() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public String getServletContextName() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public ServletRegistration getServletRegistration(String arg0) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public Map<String, ? extends ServletRegistration> getServletRegistrations() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public SessionCookieConfig getSessionCookieConfig() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public int getSessionTimeout() {
			// TODO Auto-generated method stub
			return 0;
		}

		@Override
		public String getVirtualServerName() {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public void log(String arg0) {
			// TODO Auto-generated method stub

		}

		@Override
		public void log(String arg0, Throwable arg1) {
			// TODO Auto-generated method stub

		}

		@Override
		public void removeAttribute(String arg0) {
			// TODO Auto-generated method stub

		}

		@Override
		public void setAttribute(String arg0, Object arg1) {
			// TODO Auto-generated method stub

		}

		@Override
		public boolean setInitParameter(String arg0, String arg1) {
			// TODO Auto-generated method stub
			return false;
		}

		@Override
		public void setRequestCharacterEncoding(String arg0) {
			// TODO Auto-generated method stub

		}

		@Override
		public void setResponseCharacterEncoding(String arg0) {
			// TODO Auto-generated method stub

		}

		@Override
		public void setSessionTimeout(int arg0) {
			// TODO Auto-generated method stub

		}

		@Override
		public void setSessionTrackingModes(Set<SessionTrackingMode> arg0) {
			// TODO Auto-generated method stub

		}
	}

	// Preparing environment before tests
	@BeforeEach
	void setUp() throws IOException {
		tempDir = Files.createTempDirectory("eventTest").toString();
		csvPath = tempDir + "/events.csv";
		testContext = new TestServletContext(csvPath);
	}

	// Cleaning environment after tests
	@AfterEach
	void tearDown() throws IOException {
		Files.deleteIfExists(Paths.get(csvPath));
		Files.deleteIfExists(Paths.get(tempDir));
	}

	// Event Class Tests
	@Test
	void testCreateEvent() {
		Event event = new Event("Event", "2025-01-07T20:11", "2025-01-07T20:12", "Room 1", "Discuss project", "Sarah", false);
		
		assertEquals("Event", event.getTitle());
		assertEquals("2025-01-07T20:11", event.getStartTime());
		assertEquals("2025-01-07T20:12", event.getEndTime());
		assertEquals("Room 1", event.getLocation());
		assertEquals("Discuss project", event.getNotes());
		assertEquals("Sarah", event.getAttendees());
		assertFalse(event.isAttended());
	}

	@Test
	void testConvertEventToCSV() {
		Event event = new Event("Event", "2025-01-07T20:11", "2025-01-07T20:12", "Room 1", "Notes", "Sarah", true);
		
		String csv = event.toCSV();
		Event parsedEvent = Event.fromCSV(csv);

		assertEquals(event.getTitle(), parsedEvent.getTitle());
		assertEquals(event.getStartTime(), parsedEvent.getStartTime());
		assertEquals(event.getEndTime(), parsedEvent.getEndTime());
		assertEquals(event.getLocation(), parsedEvent.getLocation());
		assertEquals(event.getNotes(), parsedEvent.getNotes());
		assertEquals(event.getAttendees(), parsedEvent.getAttendees());
		assertEquals(event.isAttended(), parsedEvent.isAttended());
	}

	@Test
	void testSetterMethods() {
		Event event = new Event("Event", "2025-01-07T20:11", "2025-01-07T20:12", "Room 1", "Notes", "Sarah", true);

		event.setTitle("Event");
		event.setStartTime("2025-01-07T20:11");
		event.setEndTime("2025-01-07T20:12");
		event.setLocation("Room 1");
		event.setNotes("Notes");
		event.setAttendees("Sarah");
		event.setAttended(true);

		assertEquals("Event", event.getTitle());
		assertEquals("2025-01-07T20:11", event.getStartTime());
		assertEquals("2025-01-07T20:12", event.getEndTime());
		assertEquals("Room 1", event.getLocation());
		assertEquals("Notes", event.getNotes());
		assertEquals("Sarah", event.getAttendees());
		assertTrue(event.isAttended());
	}

	// EventManager Class Tests
	@Test
	void testSaveAndLoadEvent() throws IOException {
		Event event = new Event("Event 1", "2025-01-07T10:00", "2025-01-07T11:00", "Room 1", "Notes", "Sarah", false);
		
		EventManager.saveEvent(event, testContext);
		List<Event> loadedEvents = EventManager.loadEvents(testContext);
		assertEquals(1, loadedEvents.size());
		Event loadedEvent = loadedEvents.get(0);
		
		assertEquals(event.getTitle(), loadedEvent.getTitle());
		assertEquals(event.getStartTime(), loadedEvent.getStartTime());
		assertEquals(event.getEndTime(), loadedEvent.getEndTime());
		assertEquals(event.getLocation(), loadedEvent.getLocation());
		assertEquals(event.getNotes(), loadedEvent.getNotes());
		assertEquals(event.getAttendees(), loadedEvent.getAttendees());
		assertEquals(event.isAttended(), loadedEvent.isAttended());
	}

	@Test
	void testSaveAndLoadEvents() throws IOException {
		
	    String context = "testContext"; // Replace TestServletContext with a simple String
		Event event1 = new Event("Event 1", "2025-01-07T10:00", "2025-01-07T11:00", "Room 1", "Notes 1", "Sarah", false);
		Event event2 = new Event("Event 2", "2025-01-07T14:00", "2025-01-07T15:00", "Room 2", "Notes 2", "Zaakiya", false);

		EventManager.saveEvent(event1, testContext);
		EventManager.saveEvent(event2, testContext);
	
		List<Event> loadedEvents = EventManager.loadEvents(testContext);
		assertEquals(2, loadedEvents.size());
		
		assertEquals("Event 1", loadedEvents.get(0).getTitle());
		assertEquals("Event 2", loadedEvents.get(1).getTitle());
	}

	@Test
	void testLoadEventsFromEmptyCSV() throws IOException {
		List<Event> events = EventManager.loadEvents(testContext);
		
		assertNotNull(events);
		assertTrue(events.isEmpty());
	}

	@Test
	void testUpdateAttendance() throws IOException {
		Event event = new Event("Event 1", "2025-01-07T10:00", "2025-01-07T11:00", "Room 1", "Notes", "Sarah", false);
		
		EventManager.saveEvent(event, testContext);
		EventManager.updateAttendance(testContext, "Event 1", true);
		
		List<Event> updatedEvents = EventManager.loadEvents(testContext);
		assertEquals(1, updatedEvents.size());
		assertTrue(updatedEvents.get(0).isAttended());
	}

    @Test
    public void testDeleteEventSpecificationWithRandomInputs() {
        EventManager eventManager = new EventManager();
        Random random = new Random();

        // Generate a random day and fixed time for start and end times
        int day = random.nextInt(30) + 1; 
        String startTime = "2024-12-" + day + " 11:00";
        String endTime = "2024-12-" + day + " 12:00";

        String title = "Event" + random.nextInt(100);
        String location = "Location" + random.nextInt(10);
        String notes = "Notes" + random.nextInt(10);
        String attendees = "Attendees" + random.nextInt(10);

        // Add a randomly generated event
        Event randomEvent = new Event(title, startTime, endTime, location, notes, attendees, false, true, attendees);
        eventManager.addEvent(randomEvent);

        // Print events before deletion
        System.out.println("Events before deletion:");
        for (Event event : eventManager.getEvents()) {
            System.out.println(event.getTitle());
        }

        assertTrue(eventManager.deleteEvent(title));

        System.out.println("Events after deletion:");
        for (Event event : eventManager.getEvents()) {
            System.out.println(event.getTitle());
        }

        assertFalse(eventManager.deleteEvent("NonExistentEvent"));
    }
    
    // Reminder Class Tests
    @Test
    public void testReminderSetting() {
        Event event = new Event("Test Event", "2025-01-14T10:00", "2025-01-14T11:00", "Room 103", "Testing reminder", "Bob", false,true,"15");
        assertEquals("15", event.getReminderTime(), "Reminder time should be correctly set");
    }

    @Test
    public void testReminderNull() {
        Event event = new Event("Test Event", "2025-01-14T10:00", "2025-01-14T11:00", "Room 103", "Testing reminder", "Bob", false);
        assertNull(event.getReminderTime(), "Reminder time should be null if not set");
    }

    @Test
    public void testEventDisplay() {
        Event event = new Event("Test Event", "2025-01-14T10:00", "2025-01-14T11:00", "Room 103", "Testing event display", "Bob", false, true, "10");
        assertTrue(event.getTitle().equals("Test Event"));
        assertTrue(event.getStartTime().equals("2025-01-14T10:00"));
    }
}