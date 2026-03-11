package boundary;

import adt.DoubleLinkedList;
import adt.ListInterface;
import control.ApplicantController;
import control.JobApplicationController;
import control.JobController;
import entity.Applicant;
import entity.Job;
import entity.JobApplication;
import utility.ClearScreenUtil;
import utility.ConsoleColors;
import utility.ValidateScanner;

public class JobApplicationUI {
    private ValidateScanner scan = new ValidateScanner();
    private JobApplicationController applicationController;
    private ApplicantController applicantController;
    private JobController jobController;

    public JobApplicationUI(JobController jobController, ApplicantController applicantController) {
        this.jobController = jobController;
        this.applicantController = applicantController;
        this.applicationController = new JobApplicationController(jobController, applicantController);
    }

    public void jobApplicationMenu() {
        ClearScreenUtil.clearScreen();
        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "        Job Application Menu        " + ConsoleColors.RESET);
        System.out.println("=====================================");

        System.out.print("Enter your Applicant ID (x-back): ");
        String input = scan.nextLine();
        if (input.equalsIgnoreCase("x")) {
            return;
        }
        
        int applicantId;
        try {
            applicantId = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID format. Please enter a number.");
            System.out.print("Press enter to continue...");
            scan.nextLine();
            return;
        }

        Applicant applicant = applicantController.searchApplicantByID(applicantId);
        if (applicant == null) {
            System.out.println("Applicant not found with ID: " + applicantId);
            System.out.print("Press enter to continue...");
            scan.nextLine();
            return;
        }

        boolean exit = false;
        while (!exit) {
            ClearScreenUtil.clearScreen();
            System.out.println("=====================================");
            System.out.println(ConsoleColors.BLUE + "        Job Application Menu        " + ConsoleColors.RESET);
            System.out.println("=====================================");
            System.out.println("Welcome, " + applicant.getName() + "!");
            System.out.println("1. View Matching Jobs");
            System.out.println("2. View Applied Jobs");
            System.out.println("3. Apply for a Job");
            System.out.println("0. Back");
            System.out.println("=====================================");

            int choice = scan.inputInt("Enter choice > ");
            
            switch (choice) {
                case 1:
                    viewMatchingJobs(applicantId);
                    break;
                case 2:
                    viewAppliedJobs(applicantId);
                    break;
                case 3:
                    applyForJob(applicantId);
                    break;
                case 0:
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice!");
                    System.out.print("Press enter to continue...");
                    scan.nextLine();
            }
        }
    }

    private void viewMatchingJobs(int applicantId) {
    ClearScreenUtil.clearScreen();
    System.out.println("=====================================");
    System.out.println(ConsoleColors.BLUE + "       Top 3 Matching Jobs         " + ConsoleColors.RESET);
    System.out.println("=====================================");

    ListInterface<Job> matchingJobs = applicationController.getMatchingJobs(applicantId);
    
    // Get top 3 jobs
    ListInterface<Job> topJobs = new DoubleLinkedList<>();
    int limit = Math.min(3, matchingJobs.getNumberOfEntries());
    for(int i = 0; i < limit; i++) {
        topJobs.add(matchingJobs.getEntry(i));
    }

    if (topJobs.isEmpty()) {
        System.out.println("No matching jobs found based on your profile.");
    } else {
        System.out.println("Your best matching jobs:");
        displayJobList(topJobs);
    }

    System.out.print("\nPress enter to continue...");
    scan.nextLine();
}

    private void viewAppliedJobs(int applicantId) {
        ClearScreenUtil.clearScreen();
        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "          Applied Jobs             " + ConsoleColors.RESET);
        System.out.println("=====================================");

        ListInterface<JobApplication> applications = applicationController.getApplicationsByApplicant(applicantId);
        
        if (applications.isEmpty()) {
            System.out.println("You haven't applied to any jobs yet.");
        } else {
            System.out.println("Your job applications:");
            System.out.println("===================================================================================");
            System.out.printf("| %-5s | %-20s | %-15s | %-15s | %-10s |\n", 
                    "ID", "Job Title", "Company", "Date", "Status");
            System.out.println("===================================================================================");
            
            for (int i = 0; i < applications.getNumberOfEntries(); i++) {
                JobApplication app = applications.getEntry(i);
                Job job = jobController.searchJobByID(app.getJobId());
                if (job != null) {
                    System.out.printf("| %-5d | %-20s | %-15s | %-15s | %-10s |\n",
                            app.getApplicationId(),
                            job.getJobTitle(),
                            job.getCompany(),
                            app.getApplicationDate().toLocalDate(),
                            app.getStatus());
                }
            }
            System.out.println("===================================================================================");
        }

        System.out.print("\nPress enter to continue...");
        scan.nextLine();
    }

    private void applyForJob(int applicantId) {
    ClearScreenUtil.clearScreen();
    System.out.println("=====================================");
    System.out.println(ConsoleColors.BLUE + "        Apply for Job (Top 3)       " + ConsoleColors.RESET);
    System.out.println("=====================================");

    ListInterface<Job> matchingJobs = applicationController.getMatchingJobs(applicantId);
    
    // Get top 3 jobs
    ListInterface<Job> topJobs = new DoubleLinkedList<>();
    int limit = Math.min(3, matchingJobs.getNumberOfEntries());
    for(int i = 0; i < limit; i++) {
        topJobs.add(matchingJobs.getEntry(i));
    }

    if (topJobs.isEmpty()) {
        System.out.println("No matching jobs found for your profile.");
        System.out.print("\nPress enter to continue...");
        scan.nextLine();
        return;
    }
    
    System.out.println("Top 3 jobs you can apply to:");
    displayJobList(topJobs);
    
    System.out.print("\nEnter job number to apply (1-3) or 0 to cancel: ");
    int choice = scan.inputInt("");
    
    if(choice < 1 || choice > topJobs.getNumberOfEntries()) {
        return;
    }

    Job selectedJob = topJobs.getEntry(choice-1);
    
    // Apply for the job
    if (applicationController.applyForJob(applicantId, selectedJob.getJobID())) {
        System.out.println("Successfully applied for " + selectedJob.getJobTitle() + "!");
    } else {
        System.out.println("You have already applied for this job or there was an error.");
    }
    
    System.out.print("Press enter to continue...");
    scan.nextLine();
}
    
    private void displayJobList(ListInterface<Job> jobs) {
        System.out.println("===================================================================================");
        System.out.printf("| %-5s | %-20s | %-15s | %-15s | %-10s | %-8s |\n", 
                "ID", "Job Title", "Company", "Location", "Type", "Salary");
        System.out.println("===================================================================================");
        
        for (int i = 0; i < jobs.getNumberOfEntries(); i++) {
            Job job = jobs.getEntry(i);
            System.out.printf("| %-5d | %-20s | %-15s | %-15s | %-10s | $%-7.2f |\n",
                    job.getJobID(),
                    job.getJobTitle(),
                    job.getCompany(),
                    job.getLocation(),
                    job.getJobType(),
                    job.getOfferSalary());
        }
        System.out.println("===================================================================================");
    }
}