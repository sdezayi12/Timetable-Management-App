<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    
<!DOCTYPE html>

<html>
<body>
<<<<<<< HEAD
   <h1>${event.title}</h1>
<p><strong>Start Time:</strong> ${event.startTime}</p>
<p><strong>End Time:</strong> ${event.endTime}</p>
<p><strong>Location:</strong> ${event.location}</p>
<p><strong>Notes:</strong> ${event.notes}</p>
<p><strong>Attendees:</strong> ${event.attendees}</p>
    <a href="DashboardController">Return to Dashboard</a>
    
  <form action="${pageContext.request.contextPath}/eventDetails" method="post">
      <input type="hidden" name="title" value="${event.title}" />
      <button type="submit">Delete Event</button>
    </form>

=======
<h1>Event Details</h1>
<h2>${event.title}</h2>
	<p><strong>Start Time:</strong> ${event.startTime}</p>
	<p><strong>End Time:</strong> ${event.endTime}</p>
	<p><strong>Location:</strong> ${event.location}</p>
	<p><strong>Notes:</strong> ${event.notes}</p>
	<p><strong>Attendees:</strong> ${event.attendees}</p>

	<form action="eventDetails" method="post">
    	<input type="hidden" name="title" value="${event.title}">
    	<input type="hidden" name="action" value="delete">
    	<button type="submit">Delete Event</button>
	</form>
	<br>
    <form action="eventDetails" method="post">
	    <input type="hidden" name="title" value="${event.title}">
	    <input type="hidden" name="action" value="updateAttendance">
	    <button type="submit" name="attended" value="true">Mark as Attended</button>
	    <button type="submit" name="attended" value="false">Mark as Not Attended</button>
	</form>
	<br>
    <a href="DashboardController">Return to Dashboard</a>
</body>
</html>
