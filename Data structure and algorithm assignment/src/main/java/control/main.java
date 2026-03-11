package control;


import utility.ValidateScanner;
import boundary.SearchUI;

public class main {
    public static void main(String[] args) {
        clearScreen();
        int choice;

        ValidateScanner validateScanner = new ValidateScanner();

        boolean run = true;
        while (run) {
            mainmenu();
            choice = validateScanner.inputInt("Please input your choice: ", 0, 4);

            switch (choice) {
                case 0:
                    System.out.println("Exiting...");
                    clearScreen();
                    System.exit(0);
                case 1: 
                    JobMainManager.startJob();
                    break;
                case 2:
                    ApplicantMainManager.startApplicant();
                    break;
                case 3:
                    new SearchUI().startSearch();
                    break;
                case 4:
                    MatchMainManager.startMatch();
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    public static void mainmenu() {
        // ANSI escape codes for colors
        String resetColor = "\u001B[0m";
        String blackColor = "\u001B[30m";
        String redColor = "\u001B[31m";
        String blueColor = "\u001B[34m";
        String boldText = "\u001B[1m";

        // Print the menu with colors and bold font
        System.out.println("----------------------------------------------------");
        System.out.println("|    " + redColor + "    TAR" + blueColor + "UMT" + resetColor + " Job Matching Portal                |");
        System.out.println("---------------------------------------------------" + resetColor);
        System.out.println("|  1. Job Operation                                |");
        System.out.println("|  2. Applicant Operation                          |");
        System.out.println("|  3. Search Operation                             |");
        System.out.println("|  4. Matching Operation                           |");
        System.out.println("|  0. Quit                                         |");
        System.out.println("----------------------------------------------------");
    }

    private static void clearScreen() {
        for (int i = 0; i < 100; i++) {
            System.out.println("");
        }
    }
}