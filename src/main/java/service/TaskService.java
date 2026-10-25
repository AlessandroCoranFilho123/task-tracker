package main.java.service;

import main.java.model.Status;

import java.io.Reader;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.io.FileWriter;
import java.io.IOException;

public class TaskService {
    static int id;
    static int last_id;

    public static int getPath() {
        Path path = Paths.get("task.json");
        if (Files.exists(path)) {
            return last_id;
        } else {
            return id = 1;
        }
    }

    public static void add (String description) {
        try (FileWriter myWriter = new FileWriter("task.json", true)) {
            myWriter.write(("{\n  ") + ("id: ") + id + (",\n  ") +
                    ("description: ") + description + (",\n  ") +
                    ("status: ") + Status.TODO + ("\n},\n"));
            System.out.printf("Task added successfully (ID %d)", id);
            id++;
            last_id = id;
        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }
}