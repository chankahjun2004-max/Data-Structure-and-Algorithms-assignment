package control;

import entity.Applicant;
import adt.DoubleLinkedList;
import adt.ListInterface;
import dao.ApplicantInitializer;
import entity.Skill;

public class ApplicantController {

    private ListInterface<Applicant> applicantList = ApplicantInitializer.initializeApplicants();

    public ApplicantController() {
        // Default constructor
    }



    public void addApplicant(Applicant applicant) {
        applicantList.add(applicant);
    }

    public boolean removeApplicant(int applicantID) {
        for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
            Applicant applicant = applicantList.getEntry(i);
            if (applicant.getApplicantID() == applicantID) {
                applicantList.removeAt(i);
                return true;
            }
        }
        return false;
    }

    public Applicant searchApplicantByID(int applicantID) {
        for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
            Applicant applicant = applicantList.getEntry(i);
            if (applicant.getApplicantID() == applicantID) {
                return applicant;
            }
        }
        return null;
    }

    public ListInterface<Applicant> searchApplicantsByName(String name) {
        ListInterface<Applicant> matchingApplicants = new DoubleLinkedList<>();
        for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
            Applicant applicant = applicantList.getEntry(i);
            if (applicant.getName().equalsIgnoreCase(name)) {
                matchingApplicants.add(applicant);
            }
        }
        return matchingApplicants;
    }

    public boolean amendApplicant(int applicantID, Applicant updatedApplicant) {
        for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
            Applicant applicant = applicantList.getEntry(i);
            if (applicant.getApplicantID() == applicantID) {
                applicantList.replace(i, updatedApplicant);
                return true;
            }
        }
        return false;
    }

    public ListInterface<Applicant> listAllApplicants() {
        return applicantList;
    }

    public ListInterface<Applicant> filterApplicantsByQualification(String qualification) {
        return applicantList.filter(a -> a.getQualification().equalsIgnoreCase(qualification));
    }

    public ListInterface<Applicant> filterApplicantsByJobPreference(String jobPreference) {
        return applicantList.filter(a -> a.getJobPreference().equalsIgnoreCase(jobPreference));
    }

    public ListInterface<Applicant> filterApplicantsBySkill(String skill) {
    return applicantList.filter(applicant -> {
        for (int i = 0; i < applicant.getSkills().getNumberOfEntries(); i++) {
            Skill s = applicant.getSkills().getEntry(i);
            if (s.getName().equalsIgnoreCase(skill)) {
                return true;
            }
        }
        return false;
    });
}
    public ListInterface<Applicant> fuzzySearchApplicants(String keyword) {
        ListInterface<Applicant> results = new DoubleLinkedList<>();
        keyword = keyword.toLowerCase();

        for (int i = 0; i < applicantList.getNumberOfEntries(); i++) {
            Applicant a = applicantList.getEntry(i);
            String name = a.getName().toLowerCase();

            // split full name and compare each part
            String[] parts = name.split(" ");
            for (String part : parts) {
                int score = utility.FuzzySearchUtil.score(part, keyword);
                if (score >= 50) {
                    results.add(a);
                    break; // stop checking other parts, we already found a match
                }
            }
        }

        results.sortBy((a1, a2) -> a1.getName().compareToIgnoreCase(a2.getName()), true);
        return results;
    }
}