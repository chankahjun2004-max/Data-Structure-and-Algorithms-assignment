package control;

import entity.Applicant;
import entity.Job;
import entity.Skill;
import adt.ListInterface;
import adt.DoubleLinkedList;
import java.util.Iterator;

public class MatchingEngineController {

    private ListInterface<Applicant> applicants;
    private ListInterface<Job> jobs;

    public MatchingEngineController(ListInterface<Applicant> applicants, ListInterface<Job> jobs) {
        this.applicants = applicants;
        this.jobs = jobs;
    }

    public Applicant getApplicantById(int applicantID) {
        return findById(applicantID, applicants);
    }

    public Job getJobById(int jobID) {
        return findById(jobID, jobs);
    }

    public ListInterface<Job> getJobsForApplicant(int applicantID) {
        Applicant applicant = getApplicantById(applicantID);
        ListInterface<Job> matchingJobs = new DoubleLinkedList<>();

        if (applicant != null) {
            Iterator<Job> jobIterator = jobs.getIterator();
            while (jobIterator.hasNext()) {
                Job job = jobIterator.next();
                if (isMatch(applicant, job)) {
                    matchingJobs.add(job);
                }
            }
        }

        return matchingJobs;
    }

    public ListInterface<Applicant> getApplicantsForJob(int jobID) {
        Job job = getJobById(jobID);
        ListInterface<Applicant> matchingApplicants = new DoubleLinkedList<>();

        if (job != null) {
            Iterator<Applicant> applicantIterator = applicants.getIterator();
            while (applicantIterator.hasNext()) {
                Applicant applicant = applicantIterator.next();
                if (isMatch(applicant, job)) {
                    matchingApplicants.add(applicant);
                }
            }
        }

        return matchingApplicants;
    }

    private <T> T findById(int id, ListInterface<T> list) {
        Iterator<T> iterator = list.getIterator();
        while (iterator.hasNext()) {
            T item = iterator.next();
            if (item instanceof Applicant && ((Applicant) item).getApplicantID() == id) {
                return item;
            } else if (item instanceof Job && ((Job) item).getJobID() == id) {
                return item;
            }
        }
        return null;
    }

    private boolean isMatch(Applicant applicant, Job job) {
        double matchScore = calculateMatchScore(applicant, job);
        return matchScore > 0; // Match if the score is greater than 0
    }

    public double calculateMatchScore(Applicant applicant, Job job) {
        double matchScore = 0.0;
        boolean hasMatchingSkill = false;


        // Get iterator for job skills
        Iterator<Skill> jobSkillsIter = job.getRequiredSkills().getIterator();

        while (jobSkillsIter.hasNext()) {
            Skill jobSkill = jobSkillsIter.next();

            // Find matching applicant skill
            boolean found = false;
            Iterator<Skill> applicantSkillsIter = applicant.getSkills().getIterator();
            while (applicantSkillsIter.hasNext()) {
                Skill applicantSkill = applicantSkillsIter.next();
                if (jobSkill.getName().equalsIgnoreCase(applicantSkill.getName())) {
                    // Match found, calculate score contribution based on proficiency
                    matchScore += Math.min(applicantSkill.getProficiency(), jobSkill.getProficiency());
                    hasMatchingSkill = true;
                    found = true;
                    break;
                }
            }

            // Optional: penalize for missing skills
            if (!found) {
                matchScore -= 2.0;
            }
        }

        // If no matching skills, return 0
        if (!hasMatchingSkill) {
            return 0.0;
        }

        // Experience and location checks
        if (applicant.getYearsOfExp() >= job.getMinExp()) {
            matchScore += 10.0;
        }

        if (applicant.getLocation().equalsIgnoreCase(job.getLocation())) {
            matchScore += 5.0;
        }

        return matchScore;
    }

}