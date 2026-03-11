package utility;

import java.util.Scanner;

public class ValidationUtils {
    private static Scanner scanner = new Scanner(System.in);
    public static String getNonEmptyInput(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String input;

        while (true) {
            System.out.print(prompt);
            input = scanner.nextLine();

            if (input == null || input.trim().isEmpty()) {
                System.out.println("Error: Input cannot be empty. Please try again.");
            } else {
                break;
            }
        }

        return input;
    }

    public static String getValidEmail(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String email;

        while (true) {
            System.out.print(prompt);
            email = scanner.nextLine();

            if (!email.matches("^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,6}$")) {
                System.out.println("Error: Invalid email. Please try again.");
            } else {
                break;
            }
        }

        return email;
    }

    public static String getValidPhone(String prompt) {
        Scanner scanner = new Scanner(System.in);
        String phone;

        while (true) {
            System.out.print(prompt);
            phone = scanner.nextLine();

            if (!phone.matches("\\d{3}-\\d{7}|\\d{3}-\\d{8}")) {
                System.out.println("Error: Invalid phone number(Format: xxx-xxxxxxx or xxx-xxxxxxxx). Please try again.");
            } else {
                break;
            }
        }

        return phone;
    }
}
