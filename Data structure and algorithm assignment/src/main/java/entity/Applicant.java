package entity;

import adt.DoubleLinkedList;


public class Applicant {
    private int applicantID;
    private String name;
    private String email;
    private String phone;
    private String qualification;
    private int yearsOfExp;
    private DoubleLinkedList<Skill> skills; // Skill name and proficiency level
    private String jobPreference;
    private String location; // Preferred location

    public Applicant(int applicantID,String name, String email, String phone,
                    String qualification, int yearsOfExp,  DoubleLinkedList<Skill> skills, String jobPreference, String location) {
        this.applicantID = applicantID;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.qualification = qualification;
        this.yearsOfExp = yearsOfExp;
        this.skills = skills;
        this.jobPreference = jobPreference;
        this.location = location;

    }

    public int getApplicantID() {
        return applicantID;
    }

    public void setApplicantID(int applicantID) {
        this.applicantID = applicantID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getQualification() {
        return qualification;
    }

    public void setQualification(String qualification) {
        this.qualification = qualification;
    }

    public int getYearsOfExp() {
        return yearsOfExp;
    }

    public void setYearsOfExp(int yearsOfExp) {
        this.yearsOfExp = yearsOfExp;
    }

    public String getJobPreference() {
        return jobPreference;
    }

    public void setJobPreference(String jobPreference) {
        this.jobPreference = jobPreference;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }
    
    public DoubleLinkedList<Skill> getSkills() {
    return skills;
}
    
    public void setSkills(DoubleLinkedList<Skill> skills) {
    this.skills = skills;
}
    
      @Override
public String toString() {
    return "Applicant ID: " + applicantID + "\n" +
            "Name: " + name + "\n" +
            "Email: " + email + "\n" +
            "Phone: " + phone + "\n" +
            "Qualification: " + qualification + "\n" +
            "Years of Experience: " + yearsOfExp + "\n" +
            "Skills: " + skills + "\n" + // Now shows skill list
            "Job Position Preference: " + jobPreference + "\n" +
            "Location: " + location + "\n";
}

}