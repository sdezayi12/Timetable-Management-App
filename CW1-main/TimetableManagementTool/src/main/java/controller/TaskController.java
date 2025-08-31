package controller;

import java.io.IOException;

import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.TaskManager;

@WebServlet("/TaskController")
public class TaskController extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Load tasks
    	String tasks = TaskManager.loadTasks(getServletContext());
        request.setAttribute("tasks", tasks);
        
        // Store the retrieved tasks as a request attribute
        RequestDispatcher dispatcher = request.getRequestDispatcher("/editTodoList.jsp");
        dispatcher.forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
    	// Get the updated tasks
    	String tasks = request.getParameter("tasks"); 
    	// Save the tasks
        TaskManager.saveTasks(getServletContext(), tasks);
        // Redirect to the dashboard
        response.sendRedirect("DashboardController"); 
    }
}