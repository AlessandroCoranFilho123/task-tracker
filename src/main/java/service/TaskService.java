package main.java.service;

import main.java.model.Status;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.*;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class TaskService {
    public String description = Formatter.task("");
    public static String status = String.valueOf(Status.TODO);
    Path JsonPath = Paths.get("tasks.json");

    public int idFinder() {
        int idFinder = 0;

        Pattern pattern = Pattern.compile(
                "\\{\\s*\"id\":\\s*(\\d+),\\s*\"description\":\\s*\"(.*?)\",\\s*\"status\":\\s*(TODO|IN-PROGRESS)" +
                        "\\s*\\}"
        );
        Matcher matcher = pattern.matcher(content);

        while (matcher.find()) {
            idFinder = Integer.parseInt(matcher.group(1));
        }
        return idFinder;
    }

    public static void add(String description) throws IOException {
        int nextId = 1;

        if (JsonPath.toFile().exists()) {
            nextId = JsonPath.indexOf(String str, int fromIndex);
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
            nextId++;
        } catch (IOException ex) {
            System.out.println("Error while writing to file");
        }
    }
}