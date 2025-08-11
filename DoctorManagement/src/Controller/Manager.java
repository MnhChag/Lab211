/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Doctor;
import java.util.*;


public class Manager {

    private final static String REGEX_SPACE = "^[A-Za-z0-9\\s]+$";
    private final static String REGEX_NO_SPACE = "^[A-Za-z0-9]+$";

    private Validation validation = new Validation();

    private ArrayList<Doctor> listDoctor = new ArrayList<>();

    public void addDoctorByID() {
        String code;
        String nameDoctor;
        String specialization;
        int Availability;
        while (true) {
            code = validation.checkInputString("please type code doctor: ", REGEX_SPACE);
            Doctor findDoctor = codeIsExisted(code);
            if (findDoctor == null) {
                nameDoctor = validation.checkInputString("Please type doctor name", REGEX_SPACE);
                specialization = validation.checkInputString("Please type doctor specialization: ", REGEX_SPACE);
                Availability = validation.checkInputInt("Please type Availability doctor: ", 1, 10);
                Doctor newDoctor = new Doctor(code, nameDoctor, specialization, Availability);
                listDoctor.add( newDoctor);
            } else {
                System.out.println("Code is existed");
            }
            displayAllDoctors();
            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }

    public void updateDoctor() {
        String code;
        String nameDoctor;
        String specialization;
        int availability;
        while (true) {
            code = validation.checkInputString("please type code doctor: ", REGEX_SPACE);
            Doctor doctorFind = codeIsExisted(code);
            if (doctorFind != null) {
                nameDoctor = validation.checkInputString("Please update doctor name", REGEX_SPACE);
                specialization = validation.checkInputString("Please update doctor specialization: ", REGEX_NO_SPACE);
                availability = validation.checkInputInt("Please update Availability doctor: ", 1, 10);
                doctorFind.setNameDoctor(nameDoctor);
                doctorFind.setSpecialization(specialization);
                doctorFind.setAvailability(availability);
            } else {
                System.out.println("Code is not existed");
            }
            displayAllDoctors();
            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }

    public void deleteDoctor() {
        String code;
        boolean continueOrNo;
        while (true) {
            code = validation.checkInputString("please type code doctor: ", REGEX_SPACE);
            Doctor doctorFind = codeIsExisted(code);
            if (doctorFind == null) {
                System.out.println("Code is not existed");
            } else {
                listDoctor.remove(doctorFind);
            }
            displayAllDoctors();
            continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }

    public String normalizeName(String name) {
        String[] nameParts = name.trim().toLowerCase().split("\\s+");
        Arrays.sort(nameParts);
        return String.join(" ", nameParts);
    }

    public ArrayList<Doctor> searchDoctorByName(String name) {
        ArrayList<Doctor> listDoctorname = new ArrayList<>();
        String nomalizedName = normalizeName(name);
        for (Doctor doctor : listDoctor) {
            String nameDoctor = doctor.getNameDoctor();
            String normalizedDoctor = normalizeName(nameDoctor);
            if (nomalizedName.equals(normalizedDoctor)) {
               listDoctorname.add(doctor);
              
            }
        }
        return listDoctorname;
    }

    public void findDoctorByName() {
        String nameDoctor;
        boolean continueOrNo;
        while (true) {
            nameDoctor = validation.checkInputString("Please type doctor Name: ", REGEX_SPACE);
            ArrayList<Doctor> findListDoctorName = searchDoctorByName(nameDoctor);
            if (findListDoctorName.size()==0) {
                System.out.println("Name doctor is not Exist.");
            } else {   
                for (Doctor doctor : findListDoctorName) {
                    System.out.println(doctor.toString());
                }
            }
             
            continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }

    }

   

    public void displayAllDoctors() {
        if (listDoctor.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }

        System.out.printf("%-10s %-20s %-20s %-15s\n", "Code", "Name", "Specialization", "Availability");
        for (Doctor doctor : listDoctor) {
            System.out.printf("%-10s %-20s %-20s %-15d\n",
                    doctor.getCode(),
                    doctor.getNameDoctor(),
                    doctor.getSpecialization(),
                    doctor.getAvailability());
        }
    }

    public void initSampleDoctors() {
        listDoctor.add(new Doctor("D001", "Dr. Minh", "Cardiology", 5));
        listDoctor.add(new Doctor("D002", "Dr. Lan", "Dermatology", 3));
        listDoctor.add(new Doctor("D003", "Dr. Hùng", "Neurology", 4));
        listDoctor.add(new Doctor("D004", "Dr. Thảo", "Pediatrics", 2));
        listDoctor.add(new Doctor("D005", "Dr. Quang", "Oncology", 6));
    }

    public Doctor codeIsExisted(String code) {
        for (Doctor doctor : listDoctor) {
            if (doctor.getCode().equals(code)) {
                return doctor;
            }

        }
        return null;
    }

}
