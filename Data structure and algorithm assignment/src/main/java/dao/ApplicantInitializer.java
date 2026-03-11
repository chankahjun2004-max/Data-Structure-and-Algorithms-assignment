package dao;

import entity.Applicant;
import entity.Skill;
import adt.DoubleLinkedList;
import adt.ListInterface;

public class ApplicantInitializer {

    private static ListInterface<Applicant> applicantList;

    public static ListInterface<Applicant> initializeApplicants() {
        if (applicantList == null) {
            applicantList = new DoubleLinkedList<>();

            // Add sample applicants with skills as DoubleLinkedList<Skill>
            applicantList.add(new Applicant(1001, "Wai kit", "john.doe@email.com", "012-3456789",
                    "Bachelor in Computer Science", 3, createSkillsList("Java", 5, "Python", 4, "SQL", 3),
                    "Software Developer", "Kuala Lumpur"));

            applicantList.add(new Applicant(1002, "Lyle", "jane.smith@email.com", "011-9876543",
                    "Master in Data Science", 5, createSkillsList("Python", 5, "R", 4, "Machine Learning", 5),
                    "Data Scientist", "Penang"));

            applicantList.add(new Applicant(1003, "Michael Jordy", "michael.j@email.com", "013-4567890",
                    "Diploma in IT", 1, createSkillsList("HTML", 4, "CSS", 4, "JavaScript", 3),
                    "Web Developer", "Johor Bahru"));

            applicantList.add(new Applicant(1004, "Sami muthu", "sarah.w@email.com", "010-1122334",
                    "Bachelor in Business Administration", 2, createSkillsList("Excel", 5, "PowerPoint", 4, "Marketing", 3),
                    "Business Analyst", "Ipoh"));

            applicantList.add(new Applicant(1005, "David", "david.b@email.com", "016-7788990",
                    "PhD in Artificial Intelligence", 7, createSkillsList("Python", 5, "TensorFlow", 5, "NLP", 4),
                    "AI Researcher", "Cyberjaya"));

            applicantList.add(new Applicant(1006, "Emily Davis", "emily.d@email.com", "017-3344556",
                    "Bachelor in Computer Engineering", 4, createSkillsList("C++", 5, "Embedded Systems", 4, "IoT", 3),
                    "Embedded Systems Engineer", "Melaka"));
        }
        return applicantList;
    }

    public static void saveApplicants(ListInterface<Applicant> updatedApplicants) {
        applicantList = updatedApplicants;
    }

    // Helper method to create a skills list using DoubleLinkedList
    private static DoubleLinkedList<Skill> createSkillsList(Object... skillsAndProficiency) {
        DoubleLinkedList<Skill> skillsList = new DoubleLinkedList<>();
        for (int i = 0; i < skillsAndProficiency.length; i += 2) {
            String skillName = (String) skillsAndProficiency[i];
            Integer proficiency = (Integer) skillsAndProficiency[i + 1];
            skillsList.add(new Skill(skillName, proficiency));
        }
        return skillsList;
    }
}