package main.java.service;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;

import static java.lang.String.valueOf;
import static main.java.model.Status.TODO;

public class TaskService {
    public static String status = valueOf(TODO);
    static Path JsonPath = Paths.get("tasks.json");
    static char idSave = '1';

    public TaskService() {
    }

    public static void add(String description) {
        int nextId = 1;

        if (JsonPath.toFile().exists()) {
            nextId = idSave;
        }

        try (FileWriter myWriter = new FileWriter("tasks.json", true)) {
            myWriter.write("""
                    {
                      "id": %d,
                      "description": "%s",
                      "status": "%s"
                    },
                    """.formatted(nextId, description.replace("\"", ""), status.toLowerCase()));
            System.out.println("Task added successfully (ID: " + nextId + ")");
            idSave = (char) nextId;
        } catch (IOException ex) {
            System.out.println("Error while writing to file");
        }
    }
}