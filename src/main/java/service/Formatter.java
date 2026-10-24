package main.java.service;

public class Formatter {

    public static String filter(String choice) {
        choice = choice.replace(" ", ",");
        String[] command = choice.split(",");
        return command[0];
    }
}

