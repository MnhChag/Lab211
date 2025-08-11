/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Candidates;
import Model.Experience;
import Model.Fresher;
import Model.Intern;
import java.util.*;
import java.lang.*;
import java.io.*;

public class Manager {

    Validation validation = new Validation();
    private static final String PHONE_VALID = "^\\d{10}\\d*$";
    private static final String EMAIL_VALID = "^[A-Za-z0-9.+-_%]+@[A-Za-z.-]+\\.[A-Za-z]{2,4}$";
    private final static String REGEX_SPACE = "^[A-Za-z0-9\\s]+$";
    private final static String REGEX_NO_SPACE = "^[A-Za-z0-9]+$";
    private final static String DAY_MONTH_YEAR = "\\b(0?[1-9]|[12][0-9]|3[01])/(0?[1-9]|1[0-2])/\\d{4}\\b";

    ArrayList<Candidates> listCandidates = new ArrayList<>();

    public Candidates inputBasicInfor() {
        while (true) {
            String id = validation.checkInputString("Enter id: ", REGEX_SPACE);
            Candidates findCsndidate = checkIdExisted(id);
            if (findCsndidate == null) {
                String firstName = validation.checkInputString("Enter First Name: ", REGEX_NO_SPACE);
                String lastName = validation.checkInputString("Enter Last Name: ", REGEX_NO_SPACE);
                int birthDay = validation.checkInputIntLimit("Enter BirthDay: ", 1900, Calendar.getInstance().get(Calendar.YEAR));
                String phone = validation.checkInputString("Enter phone number with minimum 10 character: ", PHONE_VALID);
                String address = validation.checkInputString("Enter address", REGEX_SPACE);
                String email = validation.checkInputString("Enter email format <account name>@<domain>: ", EMAIL_VALID);
                int candidateType = validation.checkInputIntLimit("Enter type candidate: ", 0, 2);
                Candidates newCandidate = new Candidates(id, firstName, lastName, birthDay, address, phone, email, candidateType);
                return newCandidate;
            } else {
                System.err.println("Candidate is existed");
                continue;
            }

        }
    }

    public Candidates checkIdExisted(String id) {
        for (Candidates candidate : listCandidates) {
            if (candidate.getCandidateId().equalsIgnoreCase(id)) {
                return candidate;
            }
        }
        return null;
    }

    public void createExpCandidate() {
        while (true) {
            Candidates basicInfor = inputBasicInfor();

            int ExpInYear = validation.checkInputIntLimit("Enter experience in year: ", 0, 100);
            String proSkill = validation.checkInputString("Enter profession: ", REGEX_SPACE);

            Experience newExperience = new Experience(basicInfor, ExpInYear, proSkill);
            listCandidates.add(newExperience);

            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }

        }
    }

    public void createFresher() {
        while (true) {
            Candidates basicInfor = inputBasicInfor();

            String graduationDate = validation.checkInputString("Enter date of graduation: ", DAY_MONTH_YEAR);
            String graduationRank = validation.checkInputGraduationRank(REGEX_NO_SPACE);

            Fresher newFresher = new Fresher(basicInfor, graduationDate, graduationRank);
            listCandidates.add(newFresher);

            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }

    public void createIntern() {
        while (true) {
            Candidates basicInfor = inputBasicInfor();

            String major = validation.checkInputString("Enter major: ", REGEX_SPACE);
            String semester = validation.checkInputString("Enter semester: ", REGEX_NO_SPACE);
            String university = validation.checkInputString("Enter university: ", REGEX_SPACE);

            Intern newIntern = new Intern(basicInfor, major, semester, university);
            listCandidates.add(newIntern);

            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }

    public void displayAllListCandidate() {
        System.out.println("============Experience Candidate==========");
        for (Candidates candidate : listCandidates) {
            if (candidate instanceof Experience) {
                System.out.println(candidate.toString());
            }
        }

        System.out.println("============Fresher Candidate==========");
        for (Candidates candidate : listCandidates) {
            if (candidate instanceof Fresher) {
                System.out.println(candidate.toString());
            }
        }

        System.out.println("============Intern Candidate==========");
        for (Candidates candidate : listCandidates) {
            if (candidate instanceof Intern) {
                System.out.println(candidate.toString());
            }
        }
    }

             

    public void searching() {
        ArrayList<Candidates> results = new ArrayList<>();
        String name = validation.checkInputString("Enter name: ", REGEX_SPACE);
        int candidateType = validation.checkInputIntLimit("Enter Candidate type: ", 0, 3);
        for (Candidates candidate : listCandidates) {
            if (candidate.getCandidateType() == candidateType) {
                if (candidate.getFirstName().contains(name) || candidate.getLastName().contains(name)) {
                    results.add(candidate);
                }
            }
        }
        if (results.isEmpty()) {
            System.err.println("No matching candidate.");
            return;
        }
        for (Candidates result : results) {
            System.out.println(result.toString());
        }
    }

    public void generate() {
        // 2 Experience
        listCandidates.add(new Experience(
                new Candidates("H1", "Nguyen", "An", 2000, "Hanoi", "0123456789", "an.nguyen@email.com", 0),
                3, "Java"
        ));
        listCandidates.add(new Experience(
                new Candidates("H2", "Tran", "Binh", 1998, "Saigon", "0987654321", "binh.tran@email.com", 0),
                5, "C#"
        ));

        // 2 Fresher
        listCandidates.add(new Fresher(
                new Candidates("H3", "Le", "Trang", 2001, "Da Nang", "0345678912", "trang.le@email.com", 1),
                "2023", "Good"
        ));
        listCandidates.add(new Fresher(
                new Candidates("H3", "Le", "Trang", 2001, "Da Nang", "0345678912", "trang.le@email.com", 1),
                "2023", "Good"
        ));
        listCandidates.add(new Fresher(
                new Candidates("H3", "Le", "Trang", 2001, "Da Nang", "0345678912", "trang.le@email.com", 1),
                "2023", "Good"
        ));
        listCandidates.add(new Fresher(
                new Candidates("H4", "Pham", "Minh", 2002, "Hai Phong", "0398765432", "minh.pham@email.com", 1),
                "2022", "Excellent"
        ));

        // 2 Intern
        listCandidates.add(new Intern(
                new Candidates("H5", "Hoang", "Nam", 2003, "Can Tho", "0911222333", "nam.hoang@email.com", 2),
                "Information Technology", "Semester 6", "FPT University"
        ));
        listCandidates.add(new Intern(
                new Candidates("H4", "Do", "Lan", 2004, "Hue", "0966112233", "lan.do@email.com", 2),
                "Business", "Semester 5", "UEH"
        ));
    }

}
