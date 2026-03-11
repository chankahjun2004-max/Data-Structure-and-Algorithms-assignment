package control;

import boundary.ApplicantUI;
import boundary.JobApplicationUI;
import control.JobController;

public class ApplicantMainManager {
    public static void startApplicant() {
        ApplicantController applicantController = new ApplicantController();
        JobController jobController = new JobController();
        ApplicantUI applicantUI = new ApplicantUI();
        JobApplicationUI jobApplicationUI = new JobApplicationUI(jobController, applicantController);
        int choice;
        do {
            choice = applicantUI.applicantMenu();
            switch (choice) {
                case 1:
                    applicantUI.addApplicantUi();
                    break;
                case 2:
                    applicantUI.removeApplicantUi();
                    break;
                case 3:
                    applicantUI.searchApplicantUi();
                    break;
                case 4:
                    applicantUI.amendApplicantUi();
                    break;
                case 5:
                    applicantUI.listApplicantsUi();
                    break;
                case 6:
                    applicantUI.filterApplicantsUi();
                    break;
                case 7:
                    applicantUI.applicantReportUi();
                    break;
                case 8:
                    jobApplicationUI.jobApplicationMenu();
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        } while (choice != 0);
    }
}