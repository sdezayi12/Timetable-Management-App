package controller;

import java.io.*;
import java.util.*;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import model.Event;
import model.EventManager;
import model.TaskManager;

@WebServlet("/DashboardController")
public class DashboardController extends HttpServlet {

	@Override 
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    // Load events
	    List<Event> events = EventManager.loadEvents(getServletContext());
	    System.out.println("Loaded " + events.size() + " events."); 
	    List<String> reminders = new ArrayList<>();
	    
	    // Filter reminders only for events that have a reminder set
	    for (Event event : events) {
	        System.out.println("Event created: " + event.getTitle() + ", Reminder: " + event.isHasReminder());
	        
	        // Check if the event has a reminder set
	        if (event.isHasReminder()) {  
	            String reminderDetails = "Event: " + event.getTitle() + " | Reminder is set";
	            reminders.add(reminderDetails);
	        }
	    }
	    
        System.out.println("Found " + reminders.size() + " reminders.");

        // Load tasks 
        String tasks = TaskManager.loadTasks(getServletContext());

        // Calculate attended events percentage
        int totalEvents = events.size();
        int attendedCount = 0;
        for (Event event : events) {
            if (event.isAttended()) {
                attendedCount++;
            }
        }
        
        double attendancePercentage = totalEvents > 0 ? ((double) attendedCount / totalEvents) * 100 : 0;

        // Set attributes for JSP
        request.setAttribute("events", events);
        request.setAttribute("tasks", tasks);
        request.setAttribute("totalEvents", totalEvents);
        request.setAttribute("attendedCount", attendedCount);
        request.setAttribute("attendancePercentage", attendancePercentage);
        request.setAttribute("reminders", reminders);
        
	    System.out.println("Found " + reminders.size() + " reminders for display.");

        RequestDispatcher dispatcher = request.getRequestDispatcher("/dashboard.jsp");
        dispatcher.forward(request, response);
       
        // Add reminders to request attributes
        request.setAttribute("reminders", reminders);
    }
	
}