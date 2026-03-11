package dao;

import entity.Job;
import entity.Skill;
import adt.DoubleLinkedList;
import adt.ListInterface;

public class JobInitializer {

    private static ListInterface<Job> jobList;

    public static ListInterface<Job> initializeJobs() {
        if (jobList == null) {
            jobList = new DoubleLinkedList<>();

            // Add sample jobs with skills as DoubleLinkedList<Skill>
            jobList.add(new Job(2001, "Software Developer", "Tech Solutions Inc.", "Kuala Lumpur",
                    "Full-time", 2, 
                    createRequiredSkills("Java", 5, "Spring Boot", 5),
                    15000.00));

            jobList.add(new Job(2002, "Data Scientist", "Data Analytics Co.", "Penang",
                    "Full-time", 3, 
                    createRequiredSkills("Python", 5, "R", 5, "SQL", 4),
                    20000.00));

            jobList.add(new Job(2003, "Web Developer", "Digital Creations", "Johor Bahru",
                    "Contract", 1, 
                    createRequiredSkills("HTML", 4, "CSS", 4, "JavaScript", 5),
                    15000.00));

            jobList.add(new Job(2004, "Business Analyst", "Global Consulting", "Kuala Lumpur",
                    "Full-time", 2, 
                    createRequiredSkills("Excel", 5, "PowerPoint", 4, "SQL", 3),
                    15000.00));

            jobList.add(new Job(2005, "AI Researcher", "Innovation Labs", "Cyberjaya",
                    "Full-time", 5, 
                    createRequiredSkills("Python", 5, "TensorFlow", 5, "PyTorch", 4),
                    25000.00));

            jobList.add(new Job(2006, "Embedded Systems Engineer", "ElectroTech", "Penang",
                    "Full-time", 3, 
                    createRequiredSkills("C++", 5, "Embedded C", 5, "RTOS", 4),
                    18000.00));

            jobList.add(new Job(2007, "Mobile App Developer", "AppWorks", "Kuala Lumpur",
                    "Remote", 2, 
                    createRequiredSkills("Flutter", 4, "Dart", 5, "Firebase", 3),
                    16000.00));

            jobList.add(new Job(2008, "DevOps Engineer", "Cloud Systems", "Cyberjaya",
                    "Full-time", 4, 
                    createRequiredSkills("AWS", 5, "Docker", 4, "Kubernetes", 4),
                    20000.00));
        }
        return jobList;
    }

    public static void saveJobs(ListInterface<Job> updatedJobs) {
        jobList = updatedJobs;
    }

    // Helper method to create a skills list for required skills
    private static DoubleLinkedList<Skill> createRequiredSkills(Object... skillsAndProficiency) {
        DoubleLinkedList<Skill> requiredSkills = new DoubleLinkedList<>();
        for (int i = 0; i < skillsAndProficiency.length; i += 2) {
            String skillName = (String) skillsAndProficiency[i];
            Integer proficiency = (Integer) skillsAndProficiency[i + 1];
            requiredSkills.add(new Skill(skillName, proficiency));
        }
        return requiredSkills;
    }

}