package com.pluralsight;

import java.util.ArrayList;
import java.util.Scanner;

public abstract class Util{
    public static Scanner scanner = new Scanner(System.in);
    public static int screen = 1;
    public Topping topping;
    public String optionSelect;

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

    public static int userPromptExtra (String message) {
        String userText;
        int extra = -1;
        do {
            System.out.println(message);
            userText = scanner.nextLine();
            if (userText.equalsIgnoreCase("y")) {
                extra = 1;
            }
            if (userText.equalsIgnoreCase("n")) {
                extra = 0;
            }
            if (extra == -1) {
                System.err.println("Invalid Entry");
            }
        } while (extra == -1);
        return extra;
    }
}
