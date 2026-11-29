package main.java.service;

import main.java.model.Status;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static java.lang.String.valueOf;

public class TaskService {
    public String description = Formatter.task("");
    public static String status = valueOf(Status.TODO);
    static Path JsonPath = Paths.get("tasks.json");
    static char idSave = '9';

    public TaskService() throws IOException {
    }

    public static void add(String description) throws IOException {
        int nextId = 1;

        if (JsonPath.toFile().exists()) {
            nextId = idSave;
        }

        try (FileWriter myWriter = new FileWriter("tasks.json", true)) {
            myWriter.write("""
                    {
                      "id": %d,
                      "description": "%s",
                      "status": %s
                    }
                    """.formatted(nextId, description.replace("\"", "\\\""), status));
            System.out.println("Task added successfully (ID: " + nextId + ")");
            idSave = (char) nextId;
            nextId++;
        } catch (IOException ex) {
            System.out.println("Error while writing to file");
        }
    }
}