package org.example.domaine.service;

import org.example.infrastructure.exception.BusinessException;

import java.util.ArrayList;
import java.util.Scanner;

public class ScannerService {

    private final Scanner scanner;

    public ScannerService() {
        this.scanner = new Scanner(System.in);
    }

    /**
     * Get string input from user
     * @param prompt Message to display to user
     * @return User input as string
     */
    public String getString(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    /**
     * Get non-empty string input from user
     * @param prompt Message to display to user
     * @return Non-empty user input as string
     */
    public String getNonEmptyString(String prompt) {
        String input;
        do {
            input = getString(prompt);
            if (input.trim().isEmpty()) {
                System.out.println("Input cannot be empty. Please try again.");
            }
        } while (input.trim().isEmpty());
        return input.trim();
    }

    /**
     * Get integer input from user with validation
     * @param prompt Message to display to user
     * @return User input as integer
     */
    public int getInt(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter a valid integer.");
            }
        }
    }

    /**
     * Get integer input within a specified range
     * @param prompt Message to display to user
     * @param min Minimum value (inclusive)
     * @param max Maximum value (inclusive)
     * @return User input as integer within range
     */
    public int getIntInRange(String prompt, int min, int max) {
        int input;
        try {
        do {
            input = getInt(prompt);
            if (input < min || input > max) {

                    throw new BusinessException("Please enter a number between " + min + " and " + max);

            }
        } while (input < min || input > max);
        return input;
        } catch (BusinessException e) {
            System.out.println("Invalid number format. Please enter a valid integer.");
            return -1;
        }
    }

    public int getEnumInt(String prompt, ArrayList<Integer> allowedValues) {
        try {
        if (allowedValues == null || allowedValues.isEmpty()) {
           throw new BusinessException("Allowed values cannot be null or empty");
        }

        int input;
        do {
            input = getInt(prompt);
            if (!allowedValues.contains(input)) {
                System.out.printf("Invalid choice. Please enter one of: %s%n",
                        allowedValues.toString().replaceAll("[\\[\\]]", ""));
            }
        } while (!allowedValues.contains(input));

        return input;
        } catch (BusinessException e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Get double input from user with validation
     * @param prompt Message to display to user
     * @return User input as double
     */
    public double getDouble(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                String input = scanner.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.println("Invalid number format. Please enter a valid decimal number.");
            }
        }
    }

    /**
     * Get positive double input from user
     * @param prompt Message to display to user
     * @return Positive user input as double
     */
    public double getPositiveDouble(String prompt) {
        double input;
        do {
            input = getDouble(prompt);
            if (input <= 0) {
                System.out.println("Please enter a positive number.");
            }
        } while (input <= 0);
        return input;
    }

    /**
     * Get boolean input from user (y/n, yes/no, true/false)
     * @param prompt Message to display to user
     * @return User input as boolean
     */
    public boolean getBoolean(String prompt) {
        while (true) {
            String input = getString(prompt + " (y/n): ").toLowerCase().trim();
            if (input.equals("y") || input.equals("yes") || input.equals("true")) {
                return true;
            } else if (input.equals("n") || input.equals("no") || input.equals("false")) {
                return false;
            } else {
                System.out.println("Please enter 'y' for yes or 'n' for no.");
            }
        }
    }

    /**
     * Display a menu and get user choice
     * @param menuTitle Title of the menu
     * @param options Array of menu options
     * @return Selected option index (1-based)
     */
    public int getMenuChoice(String menuTitle, String[] options) {
        System.out.println("\n" + menuTitle);
        System.out.println("=".repeat(menuTitle.length()));

        for (int i = 0; i < options.length; i++) {
            System.out.printf("%d. %s%n", i + 1, options[i]);
        }

        return getIntInRange("Enter your choice: ", 1, options.length);
    }

    /**
     * Wait for user to press Enter
     * @param message Message to display
     */
    public void waitForEnter(String message) {
        System.out.print(message);
        scanner.nextLine();
    }

    /**
     * Close the scanner
     */
    public void close() {
        if (scanner != null) {
            scanner.close();
        }
    }
}
