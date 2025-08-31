<html>
<body>
    <h1>Add Event</h1>
    <form action="AddEventController" method="post">
        <label for="title">Title:</label>
        <input type="text" id="title" name="title" required><br>
        <label for="startTime">Start Time:</label>
        <input type="datetime-local" id="startTime" name="startTime" required><br>
        <label for="endTime">End Time:</label>
        <input type="datetime-local" id="endTime" name="endTime" required><br>
        <label for="location">Location:</label>
        <input type="text" id="location" name="location" required><br>
        <label for="notes">Notes:</label>
        <textarea id="notes" name="notes"></textarea><br>
        <label for="attendees">Attendees:</label>
        <input type="text" id="attendees" name="attendees"><br>
        
        <button type="submit">Add Event</button>
    </form>
</body>
</html>