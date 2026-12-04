package com.pluralsight;

import java.util.Scanner;

public abstract class Util{

    public static Scanner scanner = new Scanner(System.in);
    //to switch the screens without passing it through the parameter
    public static int screen = 1;

    //prompting user with a passed message and returning a String
    public static String userPrompt (String message) {
        String userText;
        System.out.println(message);
        userText = scanner.nextLine();
        return userText;
    }

    //prompting user with a passed message and returning an integer
    public static int userPromptInt (String message) {
        int userText = -1;
        System.out.println(message);
        //in case user misinput
        try {
            userText = Integer.parseInt(scanner.nextLine());
        }
        catch (NumberFormatException e) {
            System.err.println("Invalid Entry");
        }
        return userText;
    }

    //prompts user a yes or no question
    public static int userPromptYesNoQuestion(String message) {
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
        } while (extra == -1);
        return extra;
    }
}
