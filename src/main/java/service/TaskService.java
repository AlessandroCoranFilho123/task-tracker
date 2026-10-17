package main.java.service;

import main.java.model.Status;

import java.io.*;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;
import java.util.UUID;

public class TaskService {
    public static void add () {
        Scanner sc = new Scanner(System.in);
        System.out.print("Task description: ");
        String description = sc.nextLine();

        try (FileWriter myWriter = new FileWriter("data.json", true)) {
            myWriter.write(("\n   {\n   ") + ("  id: ") + UUID.randomUUID() + (",\n   ") +
                    ("  description: ") + description.strip() + (",\n   ") +
                    ("  status: ") + Status.TODO + ("\n   },"));
            System.out.print("Task added successfully");
        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }
}