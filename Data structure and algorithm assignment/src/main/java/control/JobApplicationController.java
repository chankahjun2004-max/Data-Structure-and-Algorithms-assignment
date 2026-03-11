package control;

import adt.DoubleLinkedList;
import adt.ListInterface;
import entity.Applicant;
import entity.Job;
import entity.JobApplication;
import entity.Skill;

public class JobApplicationController {
    private ListInterface<JobApplication> applications = new DoubleLinkedList<>();
    private JobController jobController;
    private ApplicantController applicantController;

    public JobApplicationController(JobController jobController, ApplicantController applicantController) {
        this.jobController = jobController;
        this.applicantController = applicantController;
    }

    public boolean applyForJob(int applicantId, int jobId) {
        // Check if applicant exists
        Applicant applicant = applicantController.searchApplicantByID(applicantId);
        if (applicant == null) {
            return false;
        }

        // Check if job exists
        Job job = jobController.searchJobByID(jobId);
        if (job == null) {
            return false;
        }

        // Check if already applied
        for (int i = 0; i < applications.getNumberOfEntries(); i++) {
            JobApplication app = applications.getEntry(i);
            if (app.getApplicantId() == applicantId && app.getJobId() == jobId) {
                return false; // Already applied
            }
        }

        // Create new application
        JobApplication application = new JobApplication(applicantId, jobId);
        applications.add(application);
        return true;
    }

    public ListInterface<Job> getMatchingJobs(int applicantId) {
    Applicant applicant = applicantController.searchApplicantByID(applicantId);
    if (applicant == null) {
        return new DoubleLinkedList<>();
    }

    ListInterface<Job> allJobs = jobController.listAllJobs();
    ListInterface<Job> matchingJobs = new DoubleLinkedList<>();

    // Create a list of jobs with match scores
    DoubleLinkedList<ScoredJob> scoredJobs = new DoubleLinkedList<>();
    
    for (int i = 0; i < allJobs.getNumberOfEntries(); i++) {
        Job job = allJobs.getEntry(i);
        int score = calculateMatchScore(applicant, job);
        if(score > 0) {
            scoredJobs.add(new ScoredJob(job, score));
        }
    }

    // Sort by score descending
    scoredJobs.sortBy((j1, j2) -> Integer.compare(j2.score, j1.score), true);

    // Convert back to normal job list
    for(int i = 0; i < scoredJobs.getNumberOfEntries(); i++) {
        matchingJobs.add(scoredJobs.getEntry(i).job);
    }
    
    return matchingJobs;
}

private int calculateMatchScore(Applicant applicant, Job job) {
    int score = 0;
    
    // Experience match
    if(applicant.getYearsOfExp() >= job.getMinExp()) {
        score += 30;
    }
    
    // Skill match
    int skillMatches = 0;
    ListInterface<Skill> jobSkills = job.getRequiredSkills();
    for(int i = 0; i < jobSkills.getNumberOfEntries(); i++) {
        Skill jobSkill = jobSkills.getEntry(i);
        for(int j = 0; j < applicant.getSkills().getNumberOfEntries(); j++) {
            Skill applicantSkill = applicant.getSkills().getEntry(j);
            if(applicantSkill.getName().equalsIgnoreCase(jobSkill.getName()) &&
               applicantSkill.getProficiency() >= jobSkill.getProficiency()) {
                skillMatches++;
                break;
            }
        }
    }
    score += (int) ((double) skillMatches / jobSkills.getNumberOfEntries() * 50);
    
    // Job preference match
    if(!applicant.getJobPreference().isEmpty() && 
       job.getJobTitle().toLowerCase().contains(applicant.getJobPreference().toLowerCase())) {
        score += 20;
    }
    
    return score;
}

private class ScoredJob {
    Job job;
    int score;
    
    public ScoredJob(Job job, int score) {
        this.job = job;
        this.score = score;
    }
}

    private boolean checkSkillMatch(ListInterface<Skill> applicantSkills, ListInterface<Skill> jobSkills) {
        if (jobSkills.isEmpty()) {
            return true; // No skills required for the job
        }

        int matchCount = 0;
        for (int i = 0; i < jobSkills.getNumberOfEntries(); i++) {
            Skill jobSkill = jobSkills.getEntry(i);
            boolean foundMatch = false;
            
            for (int j = 0; j < applicantSkills.getNumberOfEntries(); j++) {
                Skill applicantSkill = applicantSkills.getEntry(j);
                
                if (applicantSkill.getName().equalsIgnoreCase(jobSkill.getName()) && 
                    applicantSkill.getProficiency() >= jobSkill.getProficiency()) {
                    foundMatch = true;
                    matchCount++;
                    break;
                }
            }
            
            if (!foundMatch) {
                // Missing a critical skill
                return false;
            }
        }
        
        // Must have at least 70% of required skills
        return matchCount >= (jobSkills.getNumberOfEntries() * 0.7);
    }

    public ListInterface<Job> getAppliedJobs(int applicantId) {
        ListInterface<Job> appliedJobs = new DoubleLinkedList<>();
        
        for (int i = 0; i < applications.getNumberOfEntries(); i++) {
            JobApplication app = applications.getEntry(i);
            if (app.getApplicantId() == applicantId) {
                Job job = jobController.searchJobByID(app.getJobId());
                if (job != null) {
                    appliedJobs.add(job);
                }
            }
        }
        
        return appliedJobs;
    }

    public ListInterface<JobApplication> getApplicationsByApplicant(int applicantId) {
        ListInterface<JobApplication> result = new DoubleLinkedList<>();
        
        for (int i = 0; i < applications.getNumberOfEntries(); i++) {
            JobApplication app = applications.getEntry(i);
            if (app.getApplicantId() == applicantId) {
                result.add(app);
            }
        }
        
        return result;
    }
    
    public ListInterface<JobApplication> getAllApplications() {
        return applications;
    }
}