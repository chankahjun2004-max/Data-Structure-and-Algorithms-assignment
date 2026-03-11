package boundary;

import control.MatchingEngineController;
import entity.Applicant;
import entity.Job;
import adt.ListInterface;
import utility.ClearScreenUtil;
import utility.ConsoleColors;
import utility.ValidateScanner;

public class MatchUI {

    private MatchingEngineController matchingEngineController;
    private ValidateScanner scan = new ValidateScanner();

    public MatchUI(MatchingEngineController matchingEngineController) {
        this.matchingEngineController = matchingEngineController;
    }

    public void matchMenu() {
        while (true) {
            ClearScreenUtil.clearScreen();
            System.out.println("=====================================");
            System.out.println(ConsoleColors.BLUE + "         Matching Operations        " + ConsoleColors.RESET);
            System.out.println("=====================================");
            System.out.println(
                    "1. Find Jobs for Applicant\n" +
                            "2. Find Applicants for Job\n" +
                            "0. Back"
            );
            System.out.println("=====================================");

            int choice = scan.inputInt("Enter choice > ");
            switch (choice) {
                case 1:
                    findJobsForApplicantUi();
                    break;
                case 2:
                    findApplicantsForJobUi();
                    break;
                case 0:
                    System.out.println("Returning to the previous menu...");
                    return; // Exit the menu
                default:
                    System.out.println("Invalid choice! Please try again.");
                    pause();
            }
        }
    }

    private void findJobsForApplicantUi() {
        ClearScreenUtil.clearScreen();
        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "       Find Jobs for Applicant      " + ConsoleColors.RESET);
        System.out.println("=====================================");

        int applicantID = scan.inputInt("Enter Applicant ID: ");
        Applicant applicant = matchingEngineController.getApplicantById(applicantID);

        if (applicant == null) {
            System.out.println("\nApplicant with ID " + applicantID + " not found.");
        } else {
            ListInterface<Job> jobs = matchingEngineController.getJobsForApplicant(applicantID);

            if (jobs.getNumberOfEntries() == 0) {
                System.out.println("\nNo matching jobs found for Applicant ID: " + applicantID);
            } else {
                // Sort jobs by match score in descending order
                jobs.sortBy((job1, job2) -> Double.compare(
                        matchingEngineController.calculateMatchScore(applicant, job2),
                        matchingEngineController.calculateMatchScore(applicant, job1)
                ), true);

                System.out.println("\nMatching Jobs:");
                System.out.println("----------------------------------------------------------------------------------------------------------------------------");
                System.out.printf("%-10s | %-20s | %-15s | %-15s | %-10s | %-20s | %-20s\n",
                        "Job ID", "Job Title", "Location", "Job Preference", "Match Score", "Required Skills", "Applicant Skills");
                System.out.println("----------------------------------------------------------------------------------------------------------------------------");
                for (int i = 0; i < jobs.getNumberOfEntries(); i++) {
                    Job job = jobs.getEntry(i);
                    double matchScore = matchingEngineController.calculateMatchScore(applicant, job);

                    // Skip jobs where experience does not match
                    if (applicant.getYearsOfExp() < job.getMinExp()) {
                        continue;
                    }

                    // Extract relevant details
                    String requiredSkills = job.getRequiredSkills().toString();
                    String applicantSkills = applicant.getSkills().toString();
                    String highlightColor = matchScore >= 80 ? ConsoleColors.GREEN : ConsoleColors.RESET;

                    // Display the details
                    System.out.printf("%s%-10d%s | %-20s | %-15s | %-15s | %s%-10.2f%s | %-20s | %-20s\n",
                            highlightColor, job.getJobID(), ConsoleColors.RESET,
                            job.getJobTitle(), job.getLocation(), applicant.getJobPreference(),
                            highlightColor, matchScore, ConsoleColors.RESET,
                            requiredSkills, applicantSkills);
                }
                System.out.println("----------------------------------------------------------------------------------------------------------------------------");
            }
        }

        pause();
    }

    private void findApplicantsForJobUi() {
        ClearScreenUtil.clearScreen();
        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "       Find Applicants for Job      " + ConsoleColors.RESET);
        System.out.println("=====================================");

        int jobID = scan.inputInt("Enter Job ID: ");
        Job job = matchingEngineController.getJobById(jobID);

        if (job == null) {
            System.out.println("\nJob with ID " + jobID + " not found.");
        } else {
            ListInterface<Applicant> applicants = matchingEngineController.getApplicantsForJob(jobID);

            if (applicants.getNumberOfEntries() == 0) {
                System.out.println("\nNo matching applicants found for Job ID: " + jobID);
            } else {
                // Sort applicants by match score in descending order
                applicants.sortBy((applicant1, applicant2) -> Double.compare(
                        matchingEngineController.calculateMatchScore(applicant2, job),
                        matchingEngineController.calculateMatchScore(applicant1, job)
                ), true);

                System.out.println("\nMatching Applicants:");
                System.out.println("------------------------------------------------------------------------------------------------------------");
                System.out.printf("%-15s | %-20s | %-10s | %-10s | %-20s | %-20s\n",
                        "Applicant ID", "Name", "Location", "Match Score", "Required Skills", "Applicant Skills");
                System.out.println("------------------------------------------------------------------------------------------------------------");
                for (int i = 0; i < applicants.getNumberOfEntries(); i++) {
                    Applicant applicant = applicants.getEntry(i);
                    double matchScore = matchingEngineController.calculateMatchScore(applicant, job);

                    // Skip applicants where experience does not match
                    if (applicant.getYearsOfExp() < job.getMinExp()) {
                        continue;
                    }

                    // Extract relevant details
                    String requiredSkills = job.getRequiredSkills().toString();
                    String applicantSkills = applicant.getSkills().toString();
                    String highlightColor = matchScore >= 80 ? ConsoleColors.GREEN : ConsoleColors.RESET;

                    // Display the details
                    System.out.printf("%-15d | %-20s | %-10s | %s%-10.2f%s | %-20s | %-20s\n",
                            applicant.getApplicantID(), applicant.getName(), applicant.getLocation(), highlightColor, matchScore, ConsoleColors.RESET,
                            requiredSkills, applicantSkills);
                }
                System.out.println("------------------------------------------------------------------------------------------------------------");
            }
        }

        pause();
    }
    private void pause() {
        System.out.print("\nPress enter to continue...");
        scan.inputString(""); // Wait for user to press enter
    }
}