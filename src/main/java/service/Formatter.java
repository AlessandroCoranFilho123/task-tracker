package main.java.service;

public class Formatter {

    public static String filter(String choice) {
        choice = choice.replace(" ", ",");
        String[] command = choice.split(",");
        return command[0];
    }

    public static String task(String choice) {
        choice = choice.replace(" ", ",");
        String[] command = choice.split(",", 2);
        return command[1].replace(",", " ");
    }
}

