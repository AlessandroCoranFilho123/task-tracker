package main.java.model;
import main.java.service.Formatter;
import main.java.service.TaskService;

import java.io.IOException;
import java.util.Scanner;

    public class Task {
        public static void menu() throws IOException {
            Scanner sc = new Scanner(System.in);
            String choice;
            do {
                System.out.print("\n**************************************");
                System.out.print("\n************ TASK TRACKER ************");
                System.out.print("\n**************************************");
                System.out.print("\n[ add ] - ADD TASK");
                System.out.print("\n[ update ] - UPDATE TASK");
                System.out.print("\n[ delete ] - DELETE TASK");
                System.out.print("\n[ list ] - LIST ALL TASKS");
                System.out.print("\n[ mark-in-progress ] - MARK IN PROGRESS");
                System.out.print("\n[ mark-done ] - MARK DONE");
                System.out.print("\n[ list done ] - LIST DONE");
                System.out.print("\n[ list todo ] - LIST TODO");
                System.out.print("\n[ list in-progress ] - LIST IN PROGRESS");
                System.out.print("\n[ exit ] - EXIT");
                System.out.print("\n**************************************\n");
                System.out.print("task-cli ");
                choice = sc.nextLine()
                        .trim()
                        .toLowerCase();

                if (choice.isBlank()) {
                    System.out.print("Input is blank!");
                    menu();
                }

                switch (Formatter.filter(choice)) {
                    case "add":
                        if (Formatter.task(choice).trim().isEmpty()) {
                            System.out.println("Description is blank!");
                            menu();
                        } else {
                            TaskService.add(Formatter.task(choice));
                            break;
                        }
                    case "update":
                    case "delete":
                    case "mark-in-progress":
                    case "mark-done":
                    case "list":
                    case "list done":
                    case "list todo":
                    case "list in-progress":
                        System.out.print("Not available now...");
                        break;
                    case "exit":
                        System.out.print("\nShutting down...");
                        break;
                    default:
                        System.out.print("\nInvalid choice!");
                        break;
                }
            } while (!choice.equals("exit"));
        }
    }

