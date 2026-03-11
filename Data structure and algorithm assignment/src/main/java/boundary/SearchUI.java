package boundary;

import control.ApplicantController;
import control.JobController;
import entity.Applicant;
import entity.Job;
import adt.ListInterface;

import utility.ValidateScanner;

public class SearchUI {
    private ValidateScanner scan = new ValidateScanner();
    private ApplicantController applicantController = new ApplicantController();
    private JobController jobController = new JobController();

    public void startSearch() {
        while (true) {
            System.out.println("\n========= Search Menu =========");
            System.out.println("1. Search Applicants by Name");
            System.out.println("2. Search Jobs by Title");
            System.out.println("0. Back");
            System.out.print("Enter choice > ");

            int choice = scan.nextInt();
            scan.nextLine(); // consume newline

            if (choice == 0) break;

            System.out.print("Enter search keyword: ");
            String keyword = scan.nextLine();

            switch (choice) {
                case 1 -> displayApplicants(applicantController.fuzzySearchApplicants(keyword));
                case 2 -> displayJobs(jobController.fuzzySearchJobs(keyword));
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private void displayApplicants(ListInterface<Applicant> list) {
        if (list.isEmpty()) {
            System.out.println("No applicants found.");
            return;
        }
        System.out.println("\n-- Matching Applicants --");
        for (int i = 0; i < list.getNumberOfEntries(); i++) {
            System.out.println(list.getEntry(i));
        }
    }

    private void displayJobs(ListInterface<Job> list) {
        if (list.isEmpty()) {
            System.out.println("No jobs found.");
            return;
        }
        System.out.println("\n-- Matching Jobs --");
        for (int i = 0; i < list.getNumberOfEntries(); i++) {
            System.out.println(list.getEntry(i));
        }
    }
}
