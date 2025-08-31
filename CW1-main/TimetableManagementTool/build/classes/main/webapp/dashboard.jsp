<%@ page import="java.util.List" %>
<%@ page import="model.Event" %>
<%@ page import="java.net.URLEncoder" %>

<html>
<body>
    <h1>Dashboard</h1>
    
    <h2>Timetable</h2>
    <table border="1">
        <tr>
            <th>Title</th>
            <th>Start Time</th>
            <th>End Time</th>    
        </tr>
        <%
            List<Event> events = (List<Event>) request.getAttribute("events");
            if (events != null) {
                for (Event event : events) {
        %>
         <tr>
            <td><a href="eventDetails?title=<%= URLEncoder.encode(event.getTitle(), "UTF-8") %>"><%= event.getTitle() %></a></td>
            <td><%= event.getStartTime() %></td>
            <td><%= event.getEndTime() %></td>
        </tr>
        <%
                }
            }
        %>
    </table><br>
    <a href="addEvent.jsp">Add Event</a>
    
	<h2>To-Do List</h2>
	<pre>${tasks}</pre>
	<a href="TaskController">Edit To-Do List</a>
	
	<h2>Attendance</h2>
	<p>Attended Events: ${attendedCount} / ${totalEvents}</p>
	<p>Attendance Percentage: ${attendancePercentage}%</p>

    <h2>Upcoming Reminders</h2>
    <%
        // Get the reminders from the request attribute (set in the controller)
        List<String> reminders = (List<String>) request.getAttribute("reminders");
        if (reminders != null && !reminders.isEmpty()) {
            for (String reminder : reminders) {
    %>
        <p><%= reminder %></p>
    <%
            }
        } else {
    %>
        <p>No reminders set.</p>
    <%
        }
    %>
</body>
</html>
