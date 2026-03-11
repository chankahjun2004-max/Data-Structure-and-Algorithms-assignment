/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utility;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author User
 */

public class ValidateScanner {

    Scanner scan = new Scanner(System.in);

    public double inputDouble(String str, double min, double max) { //with constraint
        boolean error;
        double output = -999;

        do {
            error = false;
            output = this.inputDouble(str);
            if (output < min || output > max) {
                error = true;
                System.err.printf("Reenter number between [ %.2f ~ %.2f ]\n", min, max);
            }
        } while (error);

        return output;
    }

    public double inputDouble(String str) {
        double output = -999;
        boolean error;

        do {
            error = false;
            System.out.print(str);
            try {
                output = scan.nextDouble();
            } catch (InputMismatchException ex) {
                System.err.println("Wrong Input. Please enter number only.");
                scan.next(); //clear buffer
                error = true;
            }
        } while (error);

        this.clearBuffer();
        return output;
    }

    public String inputString(String str) {
        System.out.print(str);
        return scan.nextLine();
    }

    public char inputChar(String str) {
        char ch = 'X';
        boolean error;

        do {
            System.out.print(str);
            error = false;
            try {
                ch = scan.nextLine().charAt(0);
            } catch (Exception e) {
                System.err.println("Incorrect input.");
                error = true;
            }
        } while (error);

        return ch;
    }

    public char inputChar(String str, String errorMsg, char[] checkChar) {
        char output;
        boolean error = true;

        do {
            output = this.inputChar(str);
            for (char ch : checkChar) {
                if (Character.toUpperCase(output) == ch) {
                    error = false;
                    break;
                }
            }

            if (error) {
                System.err.println(errorMsg);
            }
        } while (error);

        return output;
    }

    public int inputInt(String str) {
        int output = -999;
        boolean error;

        do {
            error = false;
            System.out.print(str);
            try {
                output = scan.nextInt();
            } catch (InputMismatchException ex) {
                System.err.println("Wrong Input. Please enter number only.");
                scan.next();
                error = true;
            }
        } while (error);

        this.clearBuffer();
        return output;
    }

    public int inputInt(String str, int min, int max) { //with constraint
        boolean error;
        int output = -999;

        do {
            error = false;
            output = this.inputInt(str);
            if (output < min || output > max) {
                error = true;
                System.err.println("Reenter number between [" + min
                        + "~" + max + "].");
            }
        } while (error);

        return output;
    }

    public boolean confirmation(String str) {
        char[] checkCh = {'Y', 'N'};
        char ch = inputChar(str,
                "Please enter Y/N.", checkCh);
        if (Character.toUpperCase(ch) == 'Y') {
            return true;
        }
        return false;
    }

    private void clearBuffer() {
        if (scan.hasNextLine()) {
            scan.nextLine();
        }
    }

    // Email validation method
    public String inputEmail(String prompt) {
        String email;
        boolean error;
        do {
            error = false;
            email = inputString(prompt);
            if (!isValidEmail(email)) {
                System.err.println("\u001B[31mInvalid email format. Please enter a valid email address.\u001B[0m"); // Red text
                error = true;
            }
        } while (error);
        return email;
    }

    // Phone number validation method
    public String inputPhoneNumber(String prompt) {
        String phoneNumber;
        boolean error;
        do {
            error = false;
            phoneNumber = inputString(prompt);
            if (!isValidPhoneNumber(phoneNumber)) {
                System.err.println("\u001B[31mInvalid phone number. Please enter an 11-digit phone number.\u001B[0m"); // Red text
                error = true;
            }
        } while (error);
        return phoneNumber;
    }

    // Helper method to validate email format
    public boolean isValidEmail(String email) {
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailRegex);
    }

    // Helper method to validate phone number format
    public boolean isValidPhoneNumber(String phoneNumber) {
        return phoneNumber.matches("\\d{11}");
    }

    public String nextLine() {
        return scan.nextLine();
    }

    public int nextInt() {
        while (true) {
            try {
                return scan.nextInt();
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid integer.");
                scan.next(); // Clear the invalid input
            }
        }
    }
}
