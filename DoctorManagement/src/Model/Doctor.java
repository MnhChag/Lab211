/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package Model;

import java.util.*;
import java.lang.*;
import java.io.*;

public class Doctor {
    private String code;
    private String nameDoctor;
    private String Specialization;
    private int Availability;

   
    public Doctor(String code, String nameDoctor, String Specialization, int Availability) {
        this.code = code;
        this.nameDoctor = nameDoctor;
        this.Specialization = Specialization;
        this.Availability = Availability;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getNameDoctor() {
        return nameDoctor;
    }

    public void setNameDoctor(String nameDoctor) {
        this.nameDoctor = nameDoctor;
    }

    public String getSpecialization() {
        return Specialization;
    }

    public void setSpecialization(String Specialization) {
        this.Specialization = Specialization;
    }
    
    public int getAvailability() {
        return Availability;
    }

    public void setAvailability(int Availability) {
        this.Availability = Availability;
    }

    @Override
    public String toString() {
        return this.code + " - " + this.nameDoctor + " - " + this.Specialization + " - " + this.Availability;
    }
    
    
}
