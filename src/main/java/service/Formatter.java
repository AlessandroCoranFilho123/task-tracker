package main.java.service;

public class Formatter {

    public static String filter(String choice) {
        choice = choice.replace(" ", ",");
        String[] command = choice.split(",");
        return command[0];
    }

    public static String task(String choice) {
        choice = choice.replace(" ", ",");
        String[] command = choice.split(",", 999);
        String description = "";

        for (int i = 1; i < command.length; i++) {
            description = description + command[i] + " ";
        }
        return description.trim();
    }
}

