/*

 */
package Test;

import Controller.Manager;
import Controller.Validation;
import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {

    public void display() {
        System.out.println("Program to manage worker information");
        System.out.println("1. Add a Worker.");
        System.out.println("2. Increase salary for worker.");
        System.out.println("3. Decrease for worker.");
        System.out.println("4. Show adjusted salary worker information.");
    }

    public static void main(String[] args) {
        Main main = new Main();
        Manager manager = new Manager();
        Validation validation = new Validation();
        manager.initSampleworkers();
        
        while (true) {
            main.display();

            int option = validation.checkInputInt("Please type your option: ", 0, 6);
            switch (option) {
                case 1:
                    manager.addWorkerById();//1. Add a Worker.
                    break;
                case 2:
                    manager.updateSalary("I");//2. Increase salary for worker.
                    break;
                case 3:
                    manager.updateSalary("D");//3. Decrease for worker.
                    break;
                case 4:
                    manager.displayListSalaryHistory();//4. Show adjusted salary worker information.
                    break;
                case 5:
                    manager.displayAllWorker();
                    break;
                case 0:
                    System.out.println("Exitting...");
                    System.exit(0);
                    break;
//                default:
//                    System.err.println("Invalid choice!");
//                    break;
            }
        }
    }

}
