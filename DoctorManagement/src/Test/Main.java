/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Test;

import Controller.Manager;
import Controller.Validation;
import java.util.*;
import java.lang.*;
import java.io.*;
import sun.java2d.pipe.ValidatePipe;

public class Main {
    private static Validation validation = new Validation();
    private static Manager manager = new Manager();
            
    public void display() {
        System.out.println("Doctor management program.");
        System.out.println("1. Add Doctor");
        System.out.println("2. Update Doctor.");
        System.out.println("3. Delete Doctor");
        System.out.println("4. Search Doctor.");
        System.out.println("5. Exit.");

    }

    public static void main(String[] args) {
        Main main = new Main();
        manager.initSampleDoctors(); 
        while(true){
            main.display();
            int option = validation.checkInputInt("Please type your option: ", 1, 5);
            switch(option){
                case 1:
                    //add doctor
                    manager.addDoctorByID();
                    break;
                case 2:
                    //update doctor
                    manager.updateDoctor();
                    break;
                case 3:
                    //delete doctor
                    manager.deleteDoctor();
                    break;
                case 4:
                    // search doctor
                    manager.findDoctorByName();
                    break;
                case 5:
                    System.out.println("the program is closing...");
                    return;
             
            }
            
        }
    }

}
