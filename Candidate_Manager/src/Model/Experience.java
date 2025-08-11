/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Model;

import java.util.*;
import java.lang.*;
import java.io.*;

public class Experience extends Candidates {
    private int expInYear;
    private String proSkill;

    public Experience() {
        super();
    }

   
    public Experience( Candidates c,int expInYear, String proSkill) {
       super(c.getCandidateId(), c.getFirstName(), c.getLastName(), c.getBirthDay(), c.getAddress(), c.getPhone(), c.getEmail(), c.getCandidateType());
        this.expInYear = expInYear;
        this.proSkill = proSkill;
    }

    public int getExpInYear() {
        return expInYear;
    }

    public void setExpInYear(int expInYear) {
        this.expInYear = expInYear;
    }

    public String getProSkill() {
        return proSkill;
    }

    public void setProSkill(String proSkill) {
        this.proSkill = proSkill;
    }
    
    
}
