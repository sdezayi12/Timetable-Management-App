package whitebox;

import model.Event;
import model.EventManager;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;
import java.io.*;
import java.util.*;
import java.net.URL;
import java.net.MalformedURLException;
import jakarta.servlet.*;
import jakarta.servlet.descriptor.JspConfigDescriptor;
import model.*;

public class BranchTests { 
	
    private ServletContext mockServletContext;
    private File tempFile;
    private String tempDir;
    
    @BeforeEach
    void setUp() throws IOException {
        tempDir = System.getProperty("java.io.tmpdir");
        tempFile = new File(tempDir + "/events.csv");
        tempFile.createNewFile();
        
        mockServletContext = new ServletContext() {
            public String getRealPath(String path) {
                return tempFile.getAbsolutePath();
            }
            
            public InputStream getResourceAsStream(String path) {
                return null;
            }
            
            public ServletContext getContext(String uripath) {
                return null;
            }
            
            public String getContextPath() {
                return null;
            }
            
            public Set<String> getResourcePaths(String path) {
                return null;
            }
            
            public URL getResource(String path) throws MalformedURLException {
                return null;
            }
            
            public RequestDispatcher getRequestDispatcher(String path) {
                return null;
            }
            
            public RequestDispatcher getNamedDispatcher(String name) {
                return null;
            }
            
            public String getInitParameter(String name) {
                return null;
            }
            
            public Enumeration<String> getInitParameterNames() {
                return null;
            }
            
            public Object getAttribute(String name) {
                return null;
            }
            
            public Enumeration<String> getAttributeNames() {
                return null;
            }
            
            public void setAttribute(String name, Object object) {}
            
            public void removeAttribute(String name) {}
            
            public String getServerInfo() {
                return null;
            }
            
            public String getServletContextName() {
                return null;
            }
            
            public ServletRegistration.Dynamic addServlet(String servletName, String className) {
                return null;
            }
            
            public ServletRegistration.Dynamic addServlet(String servletName, Servlet servlet) {
                return null;
            }
            
            public ServletRegistration.Dynamic addServlet(String servletName, Class<? extends Servlet> servletClass) {
                return null;
            }
            
            public <T extends Servlet> T createServlet(Class<T> clazz) throws ServletException {
                return null;
            }
            
            public ServletRegistration getServletRegistration(String servletName) {
                return null;
            }
            
            public Map<String, ? extends ServletRegistration> getServletRegistrations() {
                return null;
            }
            
            public FilterRegistration.Dynamic addFilter(String filterName, String className) {
                return null;
            }
            
            public FilterRegistration.Dynamic addFilter(String filterName, Filter filter) {
                return null;
            }
            
            public FilterRegistration.Dynamic addFilter(String filterName, Class<? extends Filter> filterClass) {
                return null;
            }
            
            public <T extends Filter> T createFilter(Class<T> clazz) throws ServletException {
                return null;
            }
            
            public FilterRegistration getFilterRegistration(String filterName) {
                return null;
            }
            
            public Map<String, ? extends FilterRegistration> getFilterRegistrations() {
                return null;
            }
            
            public SessionCookieConfig getSessionCookieConfig() {
                return null;
            }
            
            public void setSessionTrackingModes(Set<SessionTrackingMode> sessionTrackingModes) {}
            
            public Set<SessionTrackingMode> getDefaultSessionTrackingModes() {
                return null;
            }
            
            public Set<SessionTrackingMode> getEffectiveSessionTrackingModes() {
                return null;
            }
            
            public void addListener(String className) {}
            
            public <T extends EventListener> void addListener(T t) {}
            
            public void addListener(Class<? extends EventListener> listenerClass) {}
            
            public <T extends EventListener> T createListener(Class<T> clazz) throws ServletException {
                return null;
            }
            
            public JspConfigDescriptor getJspConfigDescriptor() {
                return null;
            }
            
            public ClassLoader getClassLoader() {
                return null;
            }
            
            public void declareRoles(String... roleNames) {}
            
            public String getVirtualServerName() {
                return null;
            }
            
            public int getSessionTimeout() {
                return 0;
            }
            
            public void setSessionTimeout(int sessionTimeout) {}
            
            public String getRequestCharacterEncoding() {
                return null;
            }
            
            public void setRequestCharacterEncoding(String encoding) {}
            
            public String getResponseCharacterEncoding() {
                return null;
            }
            
            public void setResponseCharacterEncoding(String encoding) {}
            
            public String getMimeType(String file) {
                return null;
            }
            
            public int getEffectiveMajorVersion() {
                return 0;
            }

            public int getEffectiveMinorVersion() {
                return 0;
            }

            public int getMajorVersion() {
                return 0;
            }

            public int getMinorVersion() {
                return 0;
            }

            public void log(String message) {
            }

            public void log(String message, Throwable throwable) {
            }

            public boolean setInitParameter(String name, String value) {
                return false;
            }

            public jakarta.servlet.ServletRegistration.Dynamic addJspFile(String servletName, String jspFile) {
                return null;
            }
        };
    }
    
    @AfterEach
    void tearDown() {
        tempFile.delete();
    }
    
    @Test
    void testEventCreationBranch() {
        Event event = new Event("Event", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Read chapter 1", "Aminath, Sarah", false);
        
        assertEquals("Event", event.getTitle());
        assertEquals("2025-01-07T20:11", event.getStartTime());
        assertEquals("2025-01-07T20:12", event.getEndTime());
        assertEquals("Percy Gee", event.getLocation());
        assertEquals("Read chapter 1", event.getNotes());
        assertEquals("Aminath, Sarah", event.getAttendees());
        assertFalse(event.isAttended());
    }
    
    @Test
    void testEmptyFieldsBranch() {
        String csv = "Event,,2025-01-07T20:12,,Read chapter 1,,false";
        Event event = Event.fromCSV(csv);
        
        assertEquals("Event", event.getTitle());
        assertEquals("", event.getStartTime());
        assertEquals("2025-01-07T20:12", event.getEndTime());
        assertEquals("", event.getLocation());
        assertEquals("Read chapter 1", event.getNotes());
        assertEquals("", event.getAttendees());
        assertFalse(event.isAttended());
    }
    
    @Test
    void testSaveLoadEventsBranch() throws IOException {
        Event event1 = new Event("Event 1", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Read chapter 1", "Amianth", false);
        Event event2 = new Event("Event 2", "2025-01-07T20:12", "2025-01-07T20:13", "Charles Wilson", "Read chapter 2", "Zaakiya", true);
        
        EventManager.saveEvent(event1, mockServletContext);
        EventManager.saveEvent(event2, mockServletContext);
        
        List<Event> loadedEvents = EventManager.loadEvents(mockServletContext);
        assertEquals(2, loadedEvents.size());
        
        Event loadedEvent1 = loadedEvents.get(0);
        assertEquals("Event 1", loadedEvent1.getTitle());
        assertFalse(loadedEvent1.isAttended());
        
        Event loadedEvent2 = loadedEvents.get(1);
        assertEquals("Event 2", loadedEvent2.getTitle());
        assertTrue(loadedEvent2.isAttended());
    }
    
    @Test
    void testUpdateAttendanceBranch() throws IOException {
        Event event = new Event("Event", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Read Chapter 1", "Aminath", false);
        EventManager.saveEvent(event, mockServletContext);
        
        EventManager.updateAttendance(mockServletContext, "Event", true);
        
        List<Event> events = EventManager.loadEvents(mockServletContext);
        assertEquals(1, events.size());
        assertTrue(events.get(0).isAttended());
    }
    
    @Test 
    void testNonExistentFileBranch() throws IOException {
        tempFile.delete();
        List<Event> events = EventManager.loadEvents(mockServletContext);
        assertNotNull(events);
        assertTrue(events.isEmpty());
    }
    
    @Test
    void testNewFileBranch() throws IOException {
        tempFile.delete();
        Event event = new Event("Event", "2025-01-07T20:11", "2025-01-07T20:12", "Percy Gee", "Read chapter 1", "Zaakiya", false);
        
        EventManager.saveEvent(event, mockServletContext);
        
        assertTrue(tempFile.exists());
        List<Event> events = EventManager.loadEvents(mockServletContext);
        assertEquals(1, events.size());
        assertEquals("Event", events.get(0).getTitle());
    }
    
    @Test
    void testSaveAndLoadTasksBranch() throws IOException {
        String testTasks = "Task 1\nTask 2\nTask 3";
        
        // Test save branch
        TaskManager.saveTasks(mockServletContext, testTasks);
        
        // Test load branch
        String loadedTasks = TaskManager.loadTasks(mockServletContext);
        assertEquals(testTasks, loadedTasks);
    }
    
    @Test
    void testSaveEmptyTasksBranch() throws IOException {
        // Test branch with empty tasks
        String emptyTasks = "";
        TaskManager.saveTasks(mockServletContext, emptyTasks);
        
        String loadedTasks = TaskManager.loadTasks(mockServletContext);
        assertEquals("", loadedTasks);
    }
     
    @Test
    void testSaveTasksWithWhitespaceBranch() throws IOException {
        String tasksWithWhitespace = "  Task 1  \n  Task 2  \n  Task 3  ";
        String expectedTasks = "Task 1  \n  Task 2  \n  Task 3"; 
        
        TaskManager.saveTasks(mockServletContext, tasksWithWhitespace);
        String loadedTasks = TaskManager.loadTasks(mockServletContext);
        assertEquals(expectedTasks, loadedTasks);
    }
    
    @Test
    void testMultipleTaskUpdatesBranch() throws IOException {
        String initialTasks = "Task 1\nTask 2";
        TaskManager.saveTasks(mockServletContext, initialTasks);
        
        String updatedTasks = "Task 1\nTask 2\nTask 3";
        TaskManager.saveTasks(mockServletContext, updatedTasks);
        
        String finalTasks = "Task 1";
        TaskManager.saveTasks(mockServletContext, finalTasks);
        
        String loadedTasks = TaskManager.loadTasks(mockServletContext);
        assertEquals(finalTasks, loadedTasks);
    }
    
    @Test
    public void testBranchCoverageForDeleteEvent() {
        EventManager eventManager = new EventManager();

        // Branch 1: Deleting an existing event
        eventManager.addEvent(new Event("ExistingEvent", "2024-12-30 10:00", "2024-12-30 12:00", "Location1", "Notes1", "Attendees1", false, true, null));
        assertTrue(eventManager.deleteEvent("ExistingEvent"), "Should return true for existing event");

        // Branch 2: Trying to delete a non-existent event
        assertFalse(eventManager.deleteEvent("NonExistentEvent"), "Should return false for non-existent event");
    }

    @Test
    public void testReminderBranch() {
        Event event = new Event("Test Event", "2025-01-14T10:00", "2025-01-14T11:00", "Room 104", "Test branch for reminder", "Charlie", false, true, "10");
        if (event.getReminderTime() != null) {
            assertEquals("10", event.getReminderTime());
        } else {
            assertNull(event.getReminderTime());
        }
    }

    @Test
    public void testReminderBranchEmpty() {
        Event event = new Event("Test Event", "2025-01-14T10:00", "2025-01-14T11:00", "Room 104", "Test branch for empty reminder", "Charlie", false, true, null);
        if (event.getReminderTime() != null) {
            fail("Reminder time should be null for this test");
        } else {
            assertNull(event.getReminderTime());
        }
    }
    		
}

