/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.*;
import java.lang.*;
import java.io.*;

public class Intern extends Candidates {

    private String major;
    private String semester;
    private String university;

    public Intern() {
        super();
    }

    public Intern(Candidates c, String major, String semester, String university) {
        super(c.getCandidateId(), c.getFirstName(), c.getLastName(), c.getBirthDay(), c.getAddress(), c.getPhone(), c.getEmail(), c.getCandidateType());;
        this.major = major;
        this.semester = semester;
        this.university = university;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getSemester() {
        return semester;
    }

    public void setSemester(String semester) {
        this.semester = semester;
    }

    public String getUniversity() {
        return university;
    }

    public void setUniversity(String university) {
        this.university = university;
    }
}
