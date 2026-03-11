package boundary;

import adt.DoubleLinkedList;
import control.JobController;
import entity.Job;
import adt.ListInterface;
import entity.Skill;
import utility.ClearScreenUtil;
import utility.ConsoleColors;
import utility.ValidateScanner;


public class JobUI {

    private ValidateScanner scan = new ValidateScanner();
    private JobController jobController = new JobController();

    public int jobMenu() {
        ClearScreenUtil.clearScreen();

        System.out.println("=====================================");
        System.out.println(ConsoleColors.BLUE + "           Job Management          " + ConsoleColors.RESET);
        System.out.println("=====================================");
        System.out.println(
                "1. Add Job\n"
                        + "2. Remove Job\n"
                        + "3. Search Job\n"
                        + "4. Amend Job\n"
                        + "5. List All Jobs\n"
                        + "6. Filter Job List\n"
                        + "7. Job Summary Reports\n"
                        + "0. Exit"
        );
        System.out.println("=====================================");

        return scan.inputInt("Enter choice > ");
    }

    public void addJobUi() {
        System.out.print("Enter Job ID (x-back): ");
        String input = scan.nextLine();
        if (input.equalsIgnoreCase("x")) {
            return;
        }
        int jobID = Integer.parseInt(input);

        System.out.print("Enter Job Title: ");
        String jobTitle = scan.nextLine();

        System.out.print("Enter Company: ");
        String company = scan.nextLine();

        System.out.print("Enter Location: ");
        String location = scan.nextLine();

        System.out.print("Enter Job Type: ");
        String jobType = scan.nextLine();

        int minExp = scan.inputInt("Enter minimum experience: ");

        DoubleLinkedList<Skill> requiredSkills = new DoubleLinkedList<>();
        System.out.println("Enter required skills (format: skill:proficiency(1-5) (eg. Java:4). Type 'done' to finish:");
        while (true) {
            String skillInput = scan.nextLine();
            if (skillInput.equalsIgnoreCase("done")) break;
            String[] skillParts = skillInput.split(":");
            if (skillParts.length == 2) {
                requiredSkills.add(new Skill(
                    skillParts[0].trim(), 
                    Integer.parseInt(skillParts[1].trim())
                ));
            }
        }

        double offerSalary = scan.inputDouble("Enter offered salary: ");

        Job newJob = new Job(jobID, jobTitle, company, location, jobType, minExp, requiredSkills, offerSalary);
        jobController.addJob(newJob);
        System.out.println("Job added successfully!");

        System.out.print("Press enter to continue...");
        scan.nextLine();
    }

    public void removeJobUi() {
        System.out.print("Enter Job ID to remove (x-back): ");
        String input = scan.nextLine();
        if (input.equalsIgnoreCase("x")) {
            return;
        }
        int jobID = Integer.parseInt(input);

        if (jobController.removeJob(jobID)) {
            System.out.println("Job removed successfully.");
        } else {
            System.out.println("Job not found.");
        }

        System.out.print("Press enter to continue...");
        scan.nextLine();
    }

    public void searchJobUi() {
        System.out.println("1. Job ID");
        System.out.println("2. Job Title");
        System.out.println("0. Back\n");

        int choice = scan.inputInt("Enter choice > ");
        switch (choice) {
            case 1:
                System.out.print("Enter Job ID: ");
                int jobID = Integer.parseInt(scan.nextLine());
                Job job = jobController.searchJobByID(jobID);
                if (job != null) {
                    System.out.println(job);
                } else {
                    System.out.println("Job not found.");
                }
                break;
            case 2:
                System.out.print("Enter Job Title: ");
                String jobTitle = scan.nextLine();
                ListInterface<Job> jobs = jobController.searchJobsByTitle(jobTitle);
                for (int i = 0; i < jobs.getNumberOfEntries(); i++) {
                    System.out.println(jobs.getEntry(i));
                }
                break;
            case 0:
                return;
        }

        System.out.print("Press enter to continue...");
        scan.nextLine();
    }

    public void amendJobUi() {
        System.out.print("Enter Job ID to amend (x-back): ");
        String input = scan.nextLine();
        if (input.equalsIgnoreCase("x")) {
            return;
        }
        int jobID = Integer.parseInt(input);

        Job job = jobController.searchJobByID(jobID);
        if (job != null) {
            System.out.print("Enter new Job Title: ");
            String newJobTitle = scan.nextLine();

            System.out.print("Enter new Company: ");
            String newCompany = scan.nextLine();

            System.out.print("Enter new Location: ");
            String newLocation = scan.nextLine();

            System.out.print("Enter new Job Type: ");
            String newJobType = scan.nextLine();

            int newMinExp = scan.inputInt("Enter new minimum experience: ");

            DoubleLinkedList<Skill> newRequiredSkills = new DoubleLinkedList<>();
            System.out.println("Enter new required skills (format: skill:proficiency). Type 'done' to finish:");
            while (true) {
                String skillInput = scan.nextLine();
                if (skillInput.equalsIgnoreCase("done")) break;
                String[] skillParts = skillInput.split(":");
                if (skillParts.length == 2) {
                    newRequiredSkills.add(new Skill(
                        skillParts[0].trim(), 
                        Integer.parseInt(skillParts[1].trim())
                    ));
                } else {
                    System.out.println("Invalid format. Try again.");
                }
            }


            double newOfferSalary = scan.inputDouble("Enter new offered salary: ");

            Job updatedJob = new Job(jobID, newJobTitle, newCompany, newLocation, newJobType, newMinExp, 
                                    newRequiredSkills, newOfferSalary);
            if (jobController.amendJob(jobID, updatedJob)) {
                System.out.println("Job updated successfully.");
            } else {
                System.out.println("Job not found.");
            }
        } else {
            System.out.println("Job not found.");
        }

        System.out.print("Press enter to continue...");
        scan.nextLine();
    }

    public void listJobsUi() {
        ListInterface<Job> jobs = jobController.listAllJobs();
        System.out.println("==================================================================================");
        System.out.printf("| %-10s | %-20s | %-15s | %-15s | %-10s | %-10s | %-15s |\n",
                "Job ID", "Job Title", "Company", "Location", "Job Type", "Min Exp", "Offered Salary");
        System.out.println("==================================================================================");

        for (int i = 0; i < jobs.getNumberOfEntries(); i++) {
            Job job = jobs.getEntry(i);
            System.out.printf("| %-10d | %-20s | %-15s | %-15s | %-10s | %-10d | %-15.2f |\n",
                    job.getJobID(), job.getJobTitle(), job.getCompany(), job.getLocation(),
                    job.getJobType(), job.getMinExp(), job.getOfferSalary());
        }

        System.out.println("==================================================================================");
        System.out.print("Press enter to go back...");
        scan.nextLine();
    }

    public void filterJobUi() {
        System.out.println("1. Company");
        System.out.println("2. Job Type");
        System.out.println("0. Back");

        int choice = scan.inputInt("Enter choice > ");
        switch (choice) {
            case 1:
                System.out.print("Enter Company: ");
                String company = scan.nextLine();
                // Placeholder for filtering by company
                break;
            case 2:
                System.out.print("Enter Job Type: ");
                String jobType = scan.nextLine();
                // Placeholder for filtering by job type
                break;
            case 0:
                return;
        }

        System.out.print("Press enter to continue...");
        scan.nextLine();
    }

    public void jobReportUi() {
        ListInterface<Job> jobs = jobController.listAllJobs();
        System.out.println("==================================================================================");
        System.out.printf("| %-10s | %-20s | %-15s | %-15s | %-10s | %-10s | %-15s |\n",
                "Job ID", "Job Title", "Company", "Location", "Job Type", "Min Exp", "Offered Salary");
        System.out.println("==================================================================================");

        for (int i = 0; i < jobs.getNumberOfEntries(); i++) {
            Job job = jobs.getEntry(i);
            System.out.printf("| %-10d | %-20s | %-15s | %-15s | %-10s | %-10d | %-15.2f |\n",
                    job.getJobID(), job.getJobTitle(), job.getCompany(), job.getLocation(),
                    job.getJobType(), job.getMinExp(), job.getOfferSalary());
        }

        System.out.println("==================================================================================");
        System.out.print("Press Enter to continue...");
        scan.nextLine();
    }
}