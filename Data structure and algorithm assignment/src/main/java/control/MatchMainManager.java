package control;

import boundary.MatchUI;
import dao.ApplicantInitializer;
import dao.JobInitializer;
import adt.ListInterface;

public class MatchMainManager {

    public static void startMatch() {
        // Initialize the applicants and jobs
        ListInterface<entity.Applicant> applicants = ApplicantInitializer.initializeApplicants();
        ListInterface<entity.Job> jobs = JobInitializer.initializeJobs();

        // Initialize the MatchingEngineController with applicants and jobs
        MatchingEngineController matchingEngineController = new MatchingEngineController(applicants, jobs);

        // Pass the controller to the MatchUI
        MatchUI matchUI = new MatchUI(matchingEngineController);

        // Start the MatchUI menu
        matchUI.matchMenu();
    }
}