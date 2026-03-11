package entity;

import adt.DoubleLinkedList;


public class Job {
    private int jobID;
    private String jobTitle;
    private String company;
    private String location;
    private String jobType;
    private int minExp;
    DoubleLinkedList<Skill> requiredSkills; // Skill name and required proficiency level
    private Double offerSalary;

    public Job(int jobID, String jobTitle, String company, String location, String jobType, int minExp,
               DoubleLinkedList<Skill> requiredSkills, Double offerSalary) {
        this.jobID = jobID;
        this.jobTitle = jobTitle;
        this.company = company;
        this.location = location;
        this.jobType = jobType;
        this.minExp = minExp;
        this.requiredSkills = requiredSkills;
        this.offerSalary = offerSalary;
    }

    public int getJobID() {
        return jobID;
    }

    public void setJobID(int jobID) {
        this.jobID = jobID;
    }

    public String getJobTitle() {
        return jobTitle;
    }

    public void setJobTitle(String jobTitle) {
        this.jobTitle = jobTitle;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getJobType() {
        return jobType;
    }

    public void setJobType(String jobType) {
        this.jobType = jobType;
    }

    public int getMinExp() {
        return minExp;
    }

    public void setMinExp(int minExp) {
        this.minExp = minExp;
    }
    
    public DoubleLinkedList<Skill> getRequiredSkills() {
        return requiredSkills;
    }
    
    public void setRequiredSkills(DoubleLinkedList<Skill> requiredSkills) {
        this.requiredSkills = requiredSkills;
    }

    public Double getOfferSalary() {
        return offerSalary;
    }

    public void setOfferSalary(Double offerSalary) {
        this.offerSalary = offerSalary;
    }
    
    @Override
public String toString() {
    return "Job ID: " + jobID +
            ", Title: " + jobTitle +
            ", Company: " + company +
            ", Location: " + location +
            ", Type: " + jobType +
            ", Min Experience: " + minExp +
            ", Required Skills: " + requiredSkills + // Now shows skill list
            ", Salary: " + offerSalary;
}
}