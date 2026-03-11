package entity;

import java.io.Serializable;
import java.time.LocalDateTime;

public class JobApplication implements Serializable {
    private int applicationId;
    private int applicantId;
    private int jobId;
    private LocalDateTime applicationDate;
    private String status; // "PENDING", "ACCEPTED", "REJECTED"
    private static int nextId = 1000;

    public JobApplication(int applicantId, int jobId) {
        this.applicationId = nextId++;
        this.applicantId = applicantId;
        this.jobId = jobId;
        this.applicationDate = LocalDateTime.now();
        this.status = "PENDING";
    }

    public int getApplicationId() {
        return applicationId;
    }

    public int getApplicantId() {
        return applicantId;
    }

    public int getJobId() {
        return jobId;
    }

    public LocalDateTime getApplicationDate() {
        return applicationDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    @Override
    public String toString() {
        return "Application ID: " + applicationId +
               ", Applicant ID: " + applicantId +
               ", Job ID: " + jobId +
               ", Date: " + applicationDate +
               ", Status: " + status;
    }
}