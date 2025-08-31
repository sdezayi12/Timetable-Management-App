package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

import model.*;

@jakarta.servlet.annotation.WebServlet("/AddEventController")
public class AddEventController extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve form parameters
        String title = request.getParameter("title");
        String startTime = request.getParameter("startTime");
        String endTime = request.getParameter("endTime");
        String location = request.getParameter("location");
        String notes = request.getParameter("notes");
        String attendees = request.getParameter("attendees");
        String reminderTime = request.getParameter("reminderTime");
        
        // Check if reminder is set 
        boolean hasReminder = reminderTime != null && !reminderTime.isEmpty();
        System.out.println("hasReminder: " + hasReminder);

        // Create an Event object
        Event event = new Event(title, startTime, endTime, location, notes, attendees, false, hasReminder, reminderTime);
        System.out.println("Event created: " + event.getTitle() + ", Reminder: " + event.isHasReminder());
        
        // Save event
        EventManager.saveEvent(event, getServletContext());

        // If reminder is set, calculate the reminder time
        if (hasReminder) {
            try {
            	// Convert reminderTime string to int
                int reminderMinutes = Integer.parseInt(reminderTime);

                LocalDateTime start = LocalDateTime.parse(startTime, DateTimeFormatter.ofPattern("yyyy-MM-dd'T'HH:mm"));
                
                // Calculate the reminder time 
                LocalDateTime calculatedReminderTime = start.minusMinutes(reminderMinutes); 
             
                Reminder reminder = new Reminder(event, calculatedReminderTime); 
                
                // Add the reminder to the Event
                EventManager.addReminder(event, calculatedReminderTime);
                
            } catch (NumberFormatException e) {
                System.out.println("Invalid reminder time format");
            }
        }

        // Fetch updated list of events/reminders
        List<Event> events = EventManager.loadEvents(getServletContext());
        List<String> reminders = new ArrayList<>();
        for (Event e : events) {
            if (e.isHasReminder()) {
                reminders.add("Reminder set for: " + e.getTitle());
            }
        }
        
        request.setAttribute("events", events);
        request.setAttribute("reminders", reminders);

        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}