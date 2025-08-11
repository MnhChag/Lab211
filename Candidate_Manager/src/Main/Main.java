/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Main;

import Controller.Manager;
import Controller.Validation;
import Model.Candidates;
import java.util.*;
import java.lang.*;
import java.io.*;
import sun.java2d.pipe.ValidatePipe;

public class Main {

    public static void display() {
        System.out.println("CANDIDATE MANAGEMENT SYSTEM\n"
                + "1.	Experience\n"
                + "2.	Fresher\n"
                + "3.	Internship\n"
                + "4.	Searching\n"
                + "5.	Exit");

    }

    public static void main(String[] args) {

        Manager manager = new Manager();
        ArrayList<Candidates> candidates = new ArrayList<>();
        Validation validation = new Validation();
        manager.generate();
        while (true) {
            display();
            int choice = validation.checkInputIntLimit("Enter your choice: ", 1, 5);
            switch (choice) {
                case 1:
                    manager.createExpCandidate();
                    break;
                case 2:
                    manager.createFresher();
                    break;
                case 3:
                    manager.createIntern();
                    break;
                case 4:
                    manager.displayAllListCandidate();
                    manager.searching();
                    break;
                case 5:
                    return;
            }
        }
    }
    
     
}
