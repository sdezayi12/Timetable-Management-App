package controller;

import java.io.IOException;
import java.util.List;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.Event;
import model.EventManager;

@WebServlet("/eventDetails")
public class EventDetailsController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	// Collect title data for selected event
    	String eventTitle = request.getParameter("title");
        List<Event> events = EventManager.loadEvents(getServletContext());
        Event selectedEvent = null;

        // Identify the selected event by title
        for (Event event : events) {
            if (event.getTitle().equalsIgnoreCase(eventTitle)) {
                selectedEvent = event;
                break;
            }
        }

        // Retrieve and display the data for the identified event
        request.setAttribute("event", selectedEvent);
        RequestDispatcher dispatcher = request.getRequestDispatcher("/eventDetails.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String eventTitle = request.getParameter("title");
        
        // Determine the type of action (delete event)
        String action = request.getParameter("action"); 
        List<Event> events = EventManager.loadEvents(getServletContext());

        if ("delete".equals(action)) {
            // Handle event deletion
            Event eventToDelete = null;

            // Find the event to delete by title
            for (Event event : events) {
                if (event.getTitle().equalsIgnoreCase(eventTitle)) {
                    eventToDelete = event;
                    break;
                }
            }

            if (eventToDelete != null) {
                // Remove the event from the list
                events.remove(eventToDelete);
                
                // Save the updated list
                EventManager.saveEvents(getServletContext(), events);
                response.sendRedirect("DashboardController");
                return;
            }
            
        } 
        
        else if ("updateAttendance".equals(action)) {
            // Handle attendance update
            boolean attended = Boolean.parseBoolean(request.getParameter("attended"));
            EventManager.updateAttendance(getServletContext(), eventTitle, attended);
        }

        // Redirect back to the dashboard
        response.sendRedirect("DashboardController");
    }
}