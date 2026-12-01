package com.pluralsight;

import java.util.Scanner;

public abstract class Util {
    public static Scanner scanner = new Scanner(System.in);

    public static String userPrompt (String message) {
        String userText;
        System.out.println(message);
        userText = scanner.nextLine();
        return userText;
    }

    public static int userPromptInt (String message) {
        int userText = -1;
        System.out.println(message);
        try {
            userText = Integer.parseInt(scanner.nextLine());
        }
        catch (NumberFormatException e) {
            System.err.println("Invalid Entry");
        }
        return userText;
    }
    public static int userPromptTopping (String message) {
        String userText;
        System.out.println(message);
        userText = scanner.nextLine();
        if (userText.equalsIgnoreCase("y")) {
            return 1;
        } else if (userText.equalsIgnoreCase("n")) {
            return 0;
        }
        return -1;
    }

    public static int userPromptExtra (String message) {
        String userText;
        System.out.println(message);
        userText = scanner.nextLine();
        if (userText.equalsIgnoreCase("y")) {
            return 1;
        } else if (userText.equalsIgnoreCase("n")) {
            return 0;
        } else {
            System.err.println("Invalid Entry");
            return -1;
        }
    }
}
