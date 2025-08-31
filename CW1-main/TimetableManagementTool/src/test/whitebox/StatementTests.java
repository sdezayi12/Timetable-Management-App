package whitebox;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;

import org.junit.jupiter.api.Test;

import jakarta.servlet.ServletContext;
import model.Event;
import model.EventManager;
import org.junit.jupiter.api.*;

import java.io.*;
import java.util.*;
import java.net.URL;
import java.net.MalformedURLException;
import jakarta.servlet.*;
import jakarta.servlet.descriptor.JspConfigDescriptor;
import model.*;

public class StatementTests {
	
    private ServletContext mockServletContext;
    private File tempEventFile;
    private File tempTaskFile;
    private String tempDir;
    
    @BeforeEach
    void setUp() throws IOException {
        // Create temporary directory and files for testing
        tempDir = System.getProperty("java.io.tmpdir");
        tempEventFile = new File(tempDir + "/events.csv");
        tempTaskFile = new File(tempDir + "/todo.txt");
        tempEventFile.createNewFile();
        tempTaskFile.createNewFile();
        
        // Create ServletContext implementation
        mockServletContext = new ServletContext() {
            public String getRealPath(String path) {
                if (path.endsWith("events.csv")) {
                    return tempEventFile.getAbsolutePath();
                } else if (path.endsWith("todo.txt")) {
                    return tempTaskFile.getAbsolutePath();
                }
                return null;
            }
            
            // All required ServletContext methods
            public int getEffectiveMajorVersion() { return 0; }
            public int getEffectiveMinorVersion() { return 0; }
            public int getMajorVersion() { return 0; }
            public int getMinorVersion() { return 0; }
            public void log(String message) {}
            public void log(String message, Throwable throwable) {}
            public boolean setInitParameter(String name, String value) { return false; }
            public ServletRegistration.Dynamic addJspFile(String servletName, String jspFile) { return null; }
            public String getContextPath() { return null; }
            public ServletContext getContext(String uripath) { return null; }
            public String getMimeType(String file) { return null; }
            public Set<String> getResourcePaths(String path) { return null; }
            public URL getResource(String path) throws MalformedURLException { return null; }
            public InputStream getResourceAsStream(String path) { return null; }
            public RequestDispatcher getRequestDispatcher(String path) { return null; }
            public RequestDispatcher getNamedDispatcher(String name) { return null; }
            public String getInitParameter(String name) { return null; }
            public Enumeration<String> getInitParameterNames() { return null; }
            public Object getAttribute(String name) { return null; }
            public Enumeration<String> getAttributeNames() { return null; }
            public void setAttribute(String name, Object object) {}
            public void removeAttribute(String name) {}
            public String getServerInfo() { return null; }
            public String getServletContextName() { return null; }
            public ServletRegistration.Dynamic addServlet(String servletName, String className) { return null; }
            public ServletRegistration.Dynamic addServlet(String servletName, Servlet servlet) { return null; }
            public ServletRegistration.Dynamic addServlet(String servletName, Class<? extends Servlet> servletClass) { return null; }
            public <T extends Servlet> T createServlet(Class<T> clazz) throws ServletException { return null; }
            public ServletRegistration getServletRegistration(String servletName) { return null; }
            public Map<String, ? extends ServletRegistration> getServletRegistrations() { return null; }
            public FilterRegistration.Dynamic addFilter(String filterName, String className) { return null; }
            public FilterRegistration.Dynamic addFilter(String filterName, Filter filter) { return null; }
            public FilterRegistration.Dynamic addFilter(String filterName, Class<? extends Filter> filterClass) { return null; }
            public <T extends Filter> T createFilter(Class<T> clazz) throws ServletException { return null; }
            public FilterRegistration getFilterRegistration(String filterName) { return null; }
            public Map<String, ? extends FilterRegistration> getFilterRegistrations() { return null; }
            public SessionCookieConfig getSessionCookieConfig() { return null; }
            public void setSessionTrackingModes(Set<SessionTrackingMode> sessionTrackingModes) {}
            public Set<SessionTrackingMode> getDefaultSessionTrackingModes() { return null; }
            public Set<SessionTrackingMode> getEffectiveSessionTrackingModes() { return null; }
            public void addListener(String className) {}
            public <T extends EventListener> void addListener(T t) {}
            public void addListener(Class<? extends EventListener> listenerClass) {}
            public <T extends EventListener> T createListener(Class<T> clazz) throws ServletException { return null; }
            public JspConfigDescriptor getJspConfigDescriptor() { return null; }
            public ClassLoader getClassLoader() { return null; }
            public void declareRoles(String... roleNames) {}
            public String getVirtualServerName() { return null; }
            public int getSessionTimeout() { return 0; }
            public void setSessionTimeout(int sessionTimeout) {}
            public String getRequestCharacterEncoding() { return null; }
            public void setRequestCharacterEncoding(String encoding) {}
            public String getResponseCharacterEncoding() { return null; }
            public void setResponseCharacterEncoding(String encoding) {}
        };
    }
    
    @AfterEach
    void tearDown() {
        tempEventFile.delete();
        tempTaskFile.delete();
    }

    @Test
    public void testStatementCoverageForDeleteEvent() {
        EventManager eventManager = new EventManager();

        // Add an event and delete it
        eventManager.addEvent(new Event("TestEvent1", "2024-12-30 09:00", "2024-12-30 11:30", "Location1", "Notes1", "Attendees1", false));
        assertTrue(eventManager.deleteEvent("TestEvent1"), "Should return true for existing event");

        // Attempt to delete a non-existent event
        assertFalse(eventManager.deleteEvent("NonExistentEvent"), "Should return false for non-existent event");

        // Ensure no events remain
        assertTrue(eventManager.getEvents().isEmpty(), "Event list should be empty after deletion");

        // Attempt deletion on an empty list
        assertFalse(eventManager.deleteEvent("AnotherEvent"), "Should return false for empty event list");
    }

    @Test
    public void testEventCreation() {
        Event event = new Event("Event1", "2025-01-14T10:00", "2025-01-14T11:00", "Room 105", "Test Event", "Daniel", false, false, "20");
        assertNotNull(event);  // Statement is executed, event is created successfully
        assertEquals("Event1", event.getTitle());
        assertEquals("20", event.getReminderTime());
    }

    @Test
    public void testSaveEvent() throws IOException {
        Event event = new Event("Test Save", "2025-01-14T12:00", "2025-01-14T13:00", "Room 106", "Save this event", "Emma", false, true, "30");
        EventManager.saveEvent(event, (ServletContext) null);  
        // or
        EventManager.saveEvent(event, (String) null);  
        assertNotNull(event);  
    }

    // Event Class Tests
    @Test
    void testEventConstructorStatements() {
        Event event = new Event("Test Event", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Test Notes", "Sarah, Aminath", false);
        
        // Test each field assignment statement
        assertEquals("Test Event", event.getTitle());
        assertEquals("2025-01-07T20:11", event.getStartTime());
        assertEquals("2025-01-07T20:12", event.getEndTime());
        assertEquals("Percy Gee", event.getLocation());
        assertEquals("Test Notes", event.getNotes());
        assertEquals("Sarah, Aminath", event.getAttendees());
        assertFalse(event.isAttended());
    }

    @Test
    void testEventSetterStatements() {
        Event event = new Event("", "", "", "", "", "", false);
        
        // Test each setter statement
        event.setTitle("New Title");
        event.setStartTime("2025-01-07T20:11");
        event.setEndTime("2025-01-07T20:12");
        event.setLocation("Percy Gee");
        event.setNotes("New Notes");
        event.setAttendees("New Attendees");
        event.setAttended(true);
        
        assertEquals("New Title", event.getTitle());
        assertEquals("2025-01-07T20:11", event.getStartTime());
        assertEquals("2025-01-07T20:12", event.getEndTime());
        assertEquals("Percy Gee", event.getLocation());
        assertEquals("New Notes", event.getNotes());
        assertEquals("New Attendees", event.getAttendees());
        assertTrue(event.isAttended());
    }

    // TaskManager Tests
    @Test
    void testTaskManagerSaveLoadStatements() throws IOException {
        // Test save statements
        String tasks = "Task 1\nTask 2\nTask 3";
        TaskManager.saveTasks(mockServletContext, tasks);
        
        // Test load statements
        String loadedTasks = TaskManager.loadTasks(mockServletContext);
        assertEquals(tasks, loadedTasks);
    }

    @Test
    void testTaskManagerEmptyFileStatements() throws IOException {
        // Test empty file load statements
        tempTaskFile.delete();
        String loadedTasks = TaskManager.loadTasks(mockServletContext);
        assertEquals("", loadedTasks);
    }

    // EventManager Tests
    @Test
    void testEventManagerSaveStatements() throws IOException {
        Event event = new Event("Event", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Read chapter 1", "Sarah", false);
        
        // Test file creation statements
        tempEventFile.delete();
        EventManager.saveEvent(event, mockServletContext);
        assertTrue(tempEventFile.exists());
        
        // Test save content statements
        List<Event> events = EventManager.loadEvents(mockServletContext);
        assertEquals(1, events.size());
        assertEquals("Event", events.get(0).getTitle());
    }

    @Test
    void testEventManagerUpdateAttendanceStatements() throws IOException {
        // Test update attendance statements
        Event event = new Event("Event", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Read chapter 1", "Sarah", false);
        EventManager.saveEvent(event, mockServletContext);
        
        EventManager.updateAttendance(mockServletContext, "Event", true);
        
        List<Event> events = EventManager.loadEvents(mockServletContext);
        assertTrue(events.get(0).isAttended());
    }

    @Test
    void testEventCSVConversionStatements() {
        Event event = new Event("Event", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Read chapter 2", "Sarah", false);
        
        // Test toCSV statement
        String csv = event.toCSV();
        
        // Test fromCSV statements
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
    void testTaskManagerFileOperationStatements() throws IOException {
        // Test file path statement
        String tasks = "Task 1\nTask 2";
        TaskManager.saveTasks(mockServletContext, tasks);
        
        // Test file read statements
        try (BufferedReader reader = new BufferedReader(new FileReader(tempTaskFile))) {
            String content = reader.readLine();
            assertEquals("Task 1", content);
            content = reader.readLine();
            assertEquals("Task 2", content);
        }
    }

    @Test
    void testMultipleEventSaveLoadStatements() throws IOException {
        // Test multiple event save statements
        Event event1 = new Event("Event 1", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Read chapter 1", "Aminath", false);
        Event event2 = new Event("Event 2", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Read chapter 3", "Sarah", false);
        
        EventManager.saveEvent(event1, mockServletContext);
        EventManager.saveEvent(event2, mockServletContext);
        
        // Test load multiple events statements
        List<Event> events = EventManager.loadEvents(mockServletContext);
        assertEquals(2, events.size());
        assertEquals("Event 1", events.get(0).getTitle());
        assertEquals("Event 2", events.get(1).getTitle());
    } 
     
}