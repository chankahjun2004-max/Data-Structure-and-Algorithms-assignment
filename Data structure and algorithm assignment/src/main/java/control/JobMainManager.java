/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package control;

import boundary.JobUI;

/**
 *
 * @author chan kah jun
 */
public class JobMainManager {
    public static void startJob(){
        JobUI jobUI = new JobUI();
        int choice;
        do{
            choice = jobUI.jobMenu();
            switch (choice) {
                case 1:
                    jobUI.addJobUi();
                    break;
                case 2:
                    jobUI.removeJobUi();
                    break;
                case 3:
                    jobUI.searchJobUi();
                    break;
                case 4:
                    jobUI.amendJobUi();
                    break;
                case 5:
                    jobUI.listJobsUi();
                    break;
                case 6:
                    jobUI.filterJobUi();
                    break;
                case 7:
                    jobUI.jobReportUi();
                    break;
                case 8:
                    System.out.println("Going back...");
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
}
        }while(choice!= 0);
    }
}