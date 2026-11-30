package com.pluralsight;

import java.util.Scanner;

public abstract class Util {
    public static Scanner scanner = new Scanner(System.in);

    public static String optionSelect = "";

    public static String userPrompt () {
        String userText;
        userText = scanner.nextLine();
        return userText;
    }
}
