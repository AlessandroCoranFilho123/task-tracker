package main.java.service;

import main.java.model.Status;

import java.io.*;
import java.util.Scanner;
import java.io.FileWriter;
import java.io.IOException;

public class TaskService {
    public static int id = 1;
    public static void add () {
        Scanner sc = new Scanner(System.in);
        System.out.print("Task description: ");
        String description = sc.nextLine();

        try (FileWriter myWriter = new FileWriter("data.json", true)) {
            myWriter.write(("\n   {\n   ") + ("  id: ") + id + (",\n   ") +
                    ("  description: ") + description.strip() + (",\n   ") +
                    ("  status: ") + Status.TODO + ("\n   },"));
            System.out.printf("Task added successfully (ID %d)", id);
            id++;
        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }
}