package main.java.model;
import main.java.service.TaskService;

import java.util.Scanner;

public class Task {
    public static void menu() {
        Scanner sc = new Scanner(System.in);
        System.out.println("1.Add - 2.Update - 3.Delete");
        System.out.println("4.List all tasks");
        System.out.println("5.Exit");
        System.out.print("Choice: ");
        int choice = sc.nextInt();
        if (choice == 1) {
            TaskService.add();
        } else if (choice == 5) {
            System.out.print("Shutting down...");
            sc.close();
        } else {
            System.out.println("Invalid choice");
            System.out.println("---------------------");
            menu();
        }
    }
}

