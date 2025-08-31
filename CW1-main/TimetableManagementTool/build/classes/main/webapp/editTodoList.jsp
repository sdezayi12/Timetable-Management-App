<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
</head>
<body>
	<form action="TaskController" method="post">
	    <h1>Edit To-Do List</h1>
	    <textarea name="tasks" rows="10" cols="50">${tasks}</textarea><br/>
	    <button type="submit">Save</button>
	</form>
</body>
</html>
