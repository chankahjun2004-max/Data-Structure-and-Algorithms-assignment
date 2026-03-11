package boundary;

import adt.DoubleLinkedList;
import control.ApplicantController;
import entity.Applicant;
import adt.ListInterface;
import entity.Skill;
import utility.ClearScreenUtil;
import utility.ConsoleColors;
import utility.ValidateScanner;


public class ApplicantUI {

    private ValidateScanner scan = new ValidateScanner();
    private ApplicantController applicantController = new ApplicantController();

    public int applicantMenu() {
        ClearScreenUtil.clearScreen();

        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "       Applicant Management        " + ConsoleColors.RESET);
        System.out.println("=====================================");
        System.out.println(
                "1. Add Applicant\n" +
                "2. Remove Applicant\n" +
                "3. Search Applicant\n" +
                "4. Amend Applicant\n" +
                "5. List All Applicants\n" +
                "6. Filter Applicants\n" +
                "7. Applicant Summary Reports\n" +
                "8. Job Application Portal\n"+
                "0. Exit"
        );
        System.out.println("=====================================");

        return scan.inputInt("Enter choice > ");
    }

    public void addApplicantUi() {
        ClearScreenUtil.clearScreen();
        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "          Add New Applicant         " + ConsoleColors.RESET);
        System.out.println("=====================================");

        System.out.print("Enter Applicant ID (x-back): ");
        String input = scan.nextLine();
        if (input.equalsIgnoreCase("x")) {
            return;
        }
        int applicantID = Integer.parseInt(input);

        System.out.print("Enter Name: ");
        String name = scan.nextLine();

        System.out.print("Enter Email: ");
        String email = scan.nextLine();

        System.out.print("Enter Phone: ");
        String phone = scan.nextLine();

        System.out.print("Enter Qualification: ");
        String qualification = scan.nextLine();

        int yearsOfExp = scan.inputInt("Enter Years of Experience: ");

        System.out.println("Enter Skills (format: skill:proficiency(1-5) (e.g., Java:4). Type 'done' to finish:");
        DoubleLinkedList<Skill> skillsList = new DoubleLinkedList<>();
        while (true) {
            String skillInput = scan.nextLine();
            if (skillInput.equalsIgnoreCase("done")) break;
            String[] skillParts = skillInput.split(":");
            if (skillParts.length == 2) {
                skillsList.add(new Skill(
                        skillParts[0].trim(),
                        Integer.parseInt(skillParts[1].trim())
                ));
            } else {
                System.out.println("Invalid format. Try again.");
            }
        }

        System.out.print("Enter Job Preference: ");
        String jobPreference = scan.nextLine();

        System.out.print("Enter Location: ");
        String location = scan.nextLine();

        Applicant newApplicant = new Applicant(applicantID, name, email, phone, qualification,
                yearsOfExp, skillsList, jobPreference, location);
        applicantController.addApplicant(newApplicant);
        System.out.println("\nApplicant added successfully!");

        System.out.print("Press enter to continue...");
        scan.nextLine();
    }

    public void removeApplicantUi() {
        ClearScreenUtil.clearScreen();
        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "          Remove Applicant          " + ConsoleColors.RESET);
        System.out.println("=====================================");

        System.out.print("Enter Applicant ID to remove (x-back): ");
        String input = scan.nextLine();
        if (input.equalsIgnoreCase("x")) {
            return;
        }
        int applicantID = Integer.parseInt(input);

        if (applicantController.removeApplicant(applicantID)) {
            System.out.println("\nApplicant removed successfully.");
        } else {
            System.out.println("\nApplicant not found.");
        }

        System.out.print("Press enter to continue...");
        scan.nextLine();
    }

    public void searchApplicantUi() {
        ClearScreenUtil.clearScreen();
        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "          Search Applicant          " + ConsoleColors.RESET);
        System.out.println("=====================================");
        System.out.println("1. By Applicant ID");
        System.out.println("2. By Name");
        System.out.println("0. Back\n");

        int choice = scan.inputInt("Enter choice > ");
        ClearScreenUtil.clearScreen();
        
        switch (choice) {
            case 1:
                System.out.println("=====================================");
                System.out.println(ConsoleColors.BLUE + "       Search by Applicant ID      " + ConsoleColors.RESET);
                System.out.println("=====================================");
                System.out.print("Enter Applicant ID: ");
                int applicantID = Integer.parseInt(scan.nextLine());
                Applicant applicant = applicantController.searchApplicantByID(applicantID);
                if (applicant != null) {
                    System.out.println("\n" + applicant);
                } else {
                    System.out.println("\nApplicant not found.");
                }
                break;
            case 2:
                System.out.println("=====================================");
                System.out.println(ConsoleColors.BLUE + "         Search by Name            " + ConsoleColors.RESET);
                System.out.println("=====================================");
                System.out.print("Enter Name: ");
                String name = scan.nextLine();
                ListInterface<Applicant> applicants = applicantController.searchApplicantsByName(name);
                if (applicants.getNumberOfEntries() > 0) {
                    System.out.println("\nFound " + applicants.getNumberOfEntries() + " applicant(s):");
                    for (int i = 0; i < applicants.getNumberOfEntries(); i++) {
                        System.out.println(applicants.getEntry(i));
                    }
                } else {
                    System.out.println("\nNo applicants found with that name.");
                }
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid choice!");
        }

        System.out.print("\nPress enter to continue...");
        scan.nextLine();
    }

    public void amendApplicantUi() {
        ClearScreenUtil.clearScreen();
        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "          Amend Applicant           " + ConsoleColors.RESET);
        System.out.println("=====================================");

        System.out.print("Enter Applicant ID to amend (x-back): ");
        String input = scan.nextLine();
        if (input.equalsIgnoreCase("x")) {
            return;
        }
        int applicantID = Integer.parseInt(input);

        Applicant applicant = applicantController.searchApplicantByID(applicantID);
        if (applicant != null) {
            System.out.println("\nCurrent Applicant Details:");
            System.out.println(applicant);
            System.out.println("=====================================");
            System.out.println("Enter new details:");

            System.out.print("Name: ");
            String newName = scan.nextLine();

            System.out.print("Email: ");
            String newEmail = scan.nextLine();

            System.out.print("Phone: ");
            String newPhone = scan.nextLine();

            System.out.print("Qualification: ");
            String newQualification = scan.nextLine();

            System.out.print("Years of Experience: ");
            int newYearsOfExp = scan.inputInt("");

            System.out.print("Enter Skills (format: skill1:proficiency,skill2:proficiency): ");
            String newSkillsInput = scan.nextLine();
            DoubleLinkedList<Skill> newSkills = parseSkills(newSkillsInput);

            System.out.print("Job Preference: ");
            String newJobPreference = scan.nextLine();

            System.out.print("Location: ");
            String newLocation = scan.nextLine();

            Applicant updatedApplicant = new Applicant(applicantID, newName, newEmail, newPhone,
                    newQualification, newYearsOfExp, newSkills,
                    newJobPreference, newLocation);
            if (applicantController.amendApplicant(applicantID, updatedApplicant)) {
                System.out.println("\nApplicant updated successfully.");
            }
        } else {
            System.out.println("\nApplicant not found.");
        }

        System.out.print("Press enter to continue...");
        scan.nextLine();
    }

    public void listApplicantsUi() {
        ClearScreenUtil.clearScreen();
        System.out.println("============================================================================================================");
        System.out.println(ConsoleColors.BLUE + "                                     LIST OF ALL APPLICANTS                                   " + ConsoleColors.RESET);
        System.out.println("============================================================================================================");
        System.out.printf("| %-12s | %-20s | %-25s | %-15s | %-10s | %-15s |\n",
                "Applicant ID", "Name", "Email", "Phone", "Experience", "Job Preference");
        System.out.println("============================================================================================================");

        ListInterface<Applicant> applicants = applicantController.listAllApplicants();
        for (int i = 0; i < applicants.getNumberOfEntries(); i++) {
            Applicant applicant = applicants.getEntry(i);
            System.out.printf("| %-12d | %-20s | %-25s | %-15s | %-10d | %-15s |\n",
                    applicant.getApplicantID(), applicant.getName(), applicant.getEmail(),
                    applicant.getPhone(), applicant.getYearsOfExp(), applicant.getJobPreference());
        }

        System.out.println("============================================================================================================");
        System.out.print("Press enter to go back...");
        scan.nextLine();
    }

    public void filterApplicantsUi() {
        ClearScreenUtil.clearScreen();
        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "          Filter Applicants         " + ConsoleColors.RESET);
        System.out.println("=====================================");
        System.out.println("1. By Qualification");
        System.out.println("2. By Job Preference");
        System.out.println("3. By Skills");
        System.out.println("0. Back");

        int choice = scan.inputInt("Enter choice > ");
        ClearScreenUtil.clearScreen();
        
        switch (choice) {
            case 1:
                System.out.println("=====================================");
                System.out.println(ConsoleColors.BLUE + "      Filter by Qualification      " + ConsoleColors.RESET);
                System.out.println("=====================================");
                System.out.print("Enter Qualification: ");
                String qualification = scan.nextLine();
                ListInterface<Applicant> filteredByQualification = applicantController.filterApplicantsByQualification(qualification);
                displayFilteredApplicants(filteredByQualification, "Qualification: " + qualification);
                break;
            case 2:
                System.out.println("=====================================");
                System.out.println(ConsoleColors.BLUE + "      Filter by Job Preference     " + ConsoleColors.RESET);
                System.out.println("=====================================");
                System.out.print("Enter Job Preference: ");
                String jobPreference = scan.nextLine();
                ListInterface<Applicant> filteredByJobPreference = applicantController.filterApplicantsByJobPreference(jobPreference);
                displayFilteredApplicants(filteredByJobPreference, "Job Preference: " + jobPreference);
                break;
            case 3:
                System.out.println("=====================================");
                System.out.println(ConsoleColors.BLUE + "         Filter by Skills          " + ConsoleColors.RESET);
                System.out.println("=====================================");
                System.out.print("Enter Skill: ");
                String skill = scan.nextLine();
                ListInterface<Applicant> filteredBySkill = applicantController.filterApplicantsBySkill(skill);
                displayFilteredApplicants(filteredBySkill, "Skill: " + skill);
                break;
            case 0:
                return;
            default:
                System.out.println("Invalid choice!");
        }

        System.out.print("\nPress enter to continue...");
        scan.nextLine();
    }

    public void applicantReportUi() {
        ClearScreenUtil.clearScreen();
        System.out.println("============================================================================================================");
        System.out.println(ConsoleColors.BLUE + "                                APPLICANT SUMMARY REPORT                                   " + ConsoleColors.RESET);
        System.out.println("============================================================================================================");
        System.out.printf("| %-12s | %-20s | %-25s | %-15s | %-10s | %-15s |\n",
                "Applicant ID", "Name", "Email", "Phone", "Experience", "Job Preference");
        System.out.println("============================================================================================================");

        ListInterface<Applicant> applicants = applicantController.listAllApplicants();
        for (int i = 0; i < applicants.getNumberOfEntries(); i++) {
            Applicant applicant = applicants.getEntry(i);
            System.out.printf("| %-12d | %-20s | %-25s | %-15s | %-10d | %-15s |\n",
                    applicant.getApplicantID(), applicant.getName(), applicant.getEmail(),
                    applicant.getPhone(), applicant.getYearsOfExp(), applicant.getJobPreference());
        }

        // Add summary statistics
        System.out.println("============================================================================================================");
        System.out.println("Summary Statistics:");
        System.out.println("- Total Applicants: " + applicants.getNumberOfEntries());
        System.out.println("- Average Experience: " + calculateAverageExperience(applicants) + " years");
        System.out.println("============================================================================================================");
        System.out.print("Press Enter to continue...");
        scan.nextLine();
    }

    private void displayFilteredApplicants(ListInterface<Applicant> applicants, String filterCriteria) {
        System.out.println("\nFilter Criteria: " + filterCriteria);
        System.out.println("Number of matches: " + applicants.getNumberOfEntries());
        System.out.println("============================================================================================================");
        System.out.printf("| %-12s | %-20s | %-25s | %-15s | %-10s | %-15s |\n",
                "Applicant ID", "Name", "Email", "Phone", "Experience", "Job Preference");
        System.out.println("============================================================================================================");

        for (int i = 0; i < applicants.getNumberOfEntries(); i++) {
            Applicant applicant = applicants.getEntry(i);
            System.out.printf("| %-12d | %-20s | %-25s | %-15s | %-10d | %-15s |\n",
                    applicant.getApplicantID(), applicant.getName(), applicant.getEmail(),
                    applicant.getPhone(), applicant.getYearsOfExp(), applicant.getJobPreference());
        }

        System.out.println("============================================================================================================");
    }

    private double calculateAverageExperience(ListInterface<Applicant> applicants) {
        if (applicants.isEmpty()) return 0;
        
        int total = 0;
        for (int i = 0; i < applicants.getNumberOfEntries(); i++) {
            total += applicants.getEntry(i).getYearsOfExp();
        }
        return (double) total / applicants.getNumberOfEntries();
    }
    
    private DoubleLinkedList<Skill> parseSkills(String skillsInput) {
        DoubleLinkedList<Skill> skillsList = new DoubleLinkedList<>();
        String[] skillsArray = skillsInput.split(",");
        for (String skillEntry : skillsArray) {
            String[] skillParts = skillEntry.split(":");
            if (skillParts.length == 2) {
                String skill = skillParts[0].trim();
                int proficiency = Integer.parseInt(skillParts[1].trim());
                skillsList.add(new Skill(skill, proficiency));
            }
        }
        return skillsList;
    }
}