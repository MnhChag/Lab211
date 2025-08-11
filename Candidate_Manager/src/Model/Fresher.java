/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.*;
import java.lang.*;
import java.io.*;

public class Fresher extends Candidates {

    private String graduationDate;
    private String graduationRank;

    public Fresher() {
        super();
    }

    public Fresher(Candidates c ,String graduationDate, String graduationRank) {
        super(c.getCandidateId(), c.getFirstName(), c.getLastName(), c.getBirthDay(), c.getAddress(), c.getPhone(), c.getEmail(), c.getCandidateType());
        this.graduationDate = graduationDate;
        this.graduationRank = graduationRank;
    }

    public String getGraduationDate() {
        return graduationDate;
    }

    public void setGraduationDate(String graduationDate) {
        this.graduationDate = graduationDate;
    }

    public String getGraduationRank() {
        return graduationRank;
    }

    public void setGraduationRank(String graduationRank) {
        this.graduationRank = graduationRank;
    }

}
