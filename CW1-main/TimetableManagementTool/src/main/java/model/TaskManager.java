package model;

import java.io.*;
import jakarta.servlet.ServletContext;

public class TaskManager {

    private static String getCsvFilePath(ServletContext context) {
        return context.getRealPath("/WEB-INF/todo.txt");
    }
    
    public static String loadTasks(ServletContext context) throws IOException {
        String filePath = getCsvFilePath(context);
        File file = new File(filePath);

        // Reading file content
        if (file.exists()) {
            try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
                StringBuilder tasks = new StringBuilder();
                String line;
                while ((line = reader.readLine()) != null) {
                    tasks.append(line).append("\n");
                }
                return tasks.toString().trim();
            }
        }
        
        return ""; 
    }
    
    public static void saveTasks(ServletContext context, String tasks) throws IOException {
        String filePath = getCsvFilePath(context);
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
        	// Write tasks as plain text
            writer.write(tasks.trim()); 
        }
    }
}