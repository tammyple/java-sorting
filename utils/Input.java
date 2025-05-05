package utils;

import java.util.Scanner;

// Utility class to handle user input from the command line.
public class Input {
    private static final Scanner scanner = new Scanner(System.in);

    
    // Prompt the user and return a string.
    public static String getString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine().trim();
    }

    
    // Prompt the user and return an integer value.
    public static int getInt(String prompt) {
        System.out.print(prompt);
        return Integer.parseInt(scanner.nextLine().trim());
    }

    
    // Close the Scanner when done    
    public static void close() {
        scanner.close();
    }
}
