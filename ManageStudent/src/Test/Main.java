/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
//WELCOME TO STUDENT MANAGEMENT
//1. Create
//2. Find and Sort
//3. Update/Delete
//4. Report
//5. Exit
//(Please choose 1 to Create, 2 to Find and Sort, 3 to Update/Delete, 4 to Report and 5 to Exit program).
package Test;

import Controller.Manager;
import Controller.Validation;
import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {

    public void displayScreen() {
        System.out.println("WELCOME TO STUDENT MANAGEMENT");
        System.out.println("1. Create");
        System.out.println("2. Find and Sort");
        System.out.println("3. Update/Delete");
        System.out.println("4. Report");
        System.out.println("5. Display");
        System.out.println("6. Exist");
        System.out.println("(Please choose 1 to Create, 2 to Find and Sort, 3 to Update/Delete, 4 to Report and 5 to Exit program).");
    }

    public static void main(String[] args) {
        Validation validation = new Validation();
        Manager manager = new Manager();
        manager.generage();
        Main main = new Main();
        while (true) {
            main.displayScreen();
            int option = validation.inputInt("Input your option: ", 1, 5);
            switch (option) {
                case 1:
                    manager.create();
                    break;
                case 2:
                    manager.findAndSort();
                    break;
                case 3:
                    manager.updateOrDelete();
                    break;
                case 4:
                    manager.displayList();
                    break;
                
                case 0:
                    System.out.println("Exitting...");
                    System.exit(0);
                    break;
                default:
                    System.err.println("Invalid choice!");
                    break;
            }
        }

    }

}
