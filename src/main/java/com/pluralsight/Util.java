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
}
