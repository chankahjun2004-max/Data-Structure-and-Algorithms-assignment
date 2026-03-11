package control;

import entity.Job;
import adt.DoubleLinkedList;
import adt.ListInterface;
import dao.JobInitializer;

public class JobController {

    private ListInterface<Job> jobList;

    public JobController() {
        this.jobList  = JobInitializer.initializeJobs();

    }



    public void addJob(Job job) {
        jobList.add(job);
    }

    public boolean removeJob(int jobID) {
        for (int i = 0; i < jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            if (job.getJobID() == jobID) {
                jobList.removeAt(i);
                return true;
            }
        }
        return false;
    }

    public Job searchJobByID(int jobID) {
        for (int i = 0; i < jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            if (job.getJobID() == jobID) {
                return job;
            }
        }
        return null;
    }

    public ListInterface<Job> searchJobsByTitle(String jobTitle) {
        ListInterface<Job> matchingJobs = new DoubleLinkedList<>();
        for (int i = 0; i < jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            if (job.getJobTitle().equalsIgnoreCase(jobTitle)) {
                matchingJobs.add(job);
            }
        }
        return matchingJobs;
    }

    public boolean amendJob(int jobID, Job updatedJob) {
        for (int i = 0; i < jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            if (job.getJobID() == jobID) {
                jobList.replace(i, updatedJob);
                return true;
            }
        }
        return false;
    }

    public ListInterface<Job> listAllJobs() {
        return jobList;
    }

    public ListInterface<Job> fuzzySearchJobs(String keyword) {
        ListInterface<Job> results = new DoubleLinkedList<>();
        keyword = keyword.toLowerCase();

        for (int i = 0; i < jobList.getNumberOfEntries(); i++) {
            Job job = jobList.getEntry(i);
            String title = job.getJobTitle().toLowerCase();

            // split title and compare each word
            String[] words = title.split(" ");
            for (String word : words) {
                int score = utility.FuzzySearchUtil.score(word, keyword);
                if (score >= 50) {
                    results.add(job);
                    break; // one match is enough
                }
            }
        }

        results.sortBy((j1, j2) -> j1.getJobTitle().compareToIgnoreCase(j2.getJobTitle()), true);
        return results;
    }



}