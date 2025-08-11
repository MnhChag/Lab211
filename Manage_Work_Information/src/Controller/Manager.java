/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package Controller;

import Model.SalaryHistory;
import Model.Worker;
import java.util.*;
import java.lang.*;
import java.io.*;

public class Manager {

    public final static String REGEX_SPACE = "^[A-Za-z0-9\\s]+$";
    public final static String REGEX_NO_SPACE = "^[A-Za-z0-9]+$";
    public static final String INCREASE = "I";
    public static final String DECREASE = "D";

    private Validation validation = new Validation();
    private ArrayList<Worker> listWorker = new ArrayList<>();
    private ArrayList<SalaryHistory> listsalaryHistory = new ArrayList<>();

    public void addWorkerById() {
        String code;
        String nameWorker = "";
        int age = 0;
        int salary = 0;
        String workLocation = "";
        Boolean continueOrNo;
        while (true) {
            code = validation.checkInputString("Please type Worker ID: ", REGEX_NO_SPACE);
            Worker workerFind = codeIsExisted(code);
            if (workerFind == null) {
                nameWorker = validation.checkInputString("Please type name worker: ", REGEX_SPACE);
                age = validation.checkInputInt("please type worker age: ", 18, 50);
                salary = validation.checkInputInt("Please type salary worker", 1, Integer.MAX_VALUE);
                workLocation = validation.checkInputString("Please type location: ", REGEX_NO_SPACE);
                Worker newWorker = new Worker(code, nameWorker, age, salary, workLocation);
                listWorker.add(newWorker);
                System.out.println("updated successfully!");
            } else {
                System.out.println("Worker is existed");
                continue;
            }

            continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }

    public Worker codeIsExisted(String code) {
        for (Worker worker : listWorker) {
            if (worker.getId().equals(code)) {
                return worker;
            }
        }
        return null;
    }

    public void increaseSalary() {
        while (true) {
            String code = validation.checkInputString("Enter code: ", REGEX_NO_SPACE);
            Worker worker = codeIsExisted(code);
            if (worker == null) {
                System.out.println("Worker is not Existed");
            } else {
                int increaseAmount = validation.checkInputInt("Enter Salary: ", 1, Integer.MAX_VALUE);
                worker.setSalary(worker.getSalary() + increaseAmount);
                System.out.println("Update successfully!");

                SalaryHistory history = new SalaryHistory(
                        worker.getId(),
                        worker.getNameWorker(),
                        worker.getAge(),
                        worker.getSalary(),
                        "UP",
                        new Date());
                listsalaryHistory.add(history);

            }
            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }
    
    public void decreaseSalary() {
        while (true) {
            String code = validation.checkInputString("Enter code: ", REGEX_NO_SPACE);
            Worker worker = codeIsExisted(code);
            if (worker == null) {
                System.out.println("Worker is not Existed");
                continue;
            } else {
                int increaseAmount = validation.checkInputInt("Enter Salary: ", 1, Integer.MAX_VALUE);
                worker.setSalary(worker.getSalary() - increaseAmount);
                System.out.println("Update successfully!");

                SalaryHistory history = new SalaryHistory(
                        worker.getId(),
                        worker.getNameWorker(),
                        worker.getAge(),
                        worker.getSalary(),
                        "UP",
                        new Date());
                listsalaryHistory.add(history);

            }
            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }

    public void updateSalary(String option) {
        while (true) {
            String code = validation.checkInputString("Enter code: ", REGEX_NO_SPACE).toUpperCase();
            Worker worker = codeIsExisted(code);
            if (worker == null) {
                System.out.println("Worker is not Existed");
                continue;
               
            } else {
                if (option == INCREASE) {
                    int decreaseAmount = validation.checkInputInt("Enter Salary: ", 1, Integer.MAX_VALUE);
                    worker.setSalary(worker.getSalary() + decreaseAmount);
                } else {
                    int decreaseAmount = validation.checkInputInt("Enter Salary: ", 1, worker.getSalary());
                    worker.setSalary(worker.getSalary() - decreaseAmount);
                }
                System.out.println("Update successfully!");

                SalaryHistory history = new SalaryHistory(
                        worker.getId(),
                        worker.getNameWorker(),
                        worker.getAge(),
                        worker.getSalary(),
                        option == INCREASE ? "UP" : "DOWN",
                        new Date());
                listsalaryHistory.add(history);
            }

            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }

    public void displayListSalaryHistory() {
        if (listsalaryHistory.isEmpty()) {
            System.out.println("No workers available.");
            return;
        }

        System.out.printf("%-10s %-20s %-20s %-15s %-20s %-15s\n", "Code", "Name", "Age", "Salary", "Status", "Date");
        for (SalaryHistory history : listsalaryHistory) {
            System.out.printf("%-10s %-20s %-20s %-15d %-20s %-15s\n",
                    history.getId(),
                    history.getNameWorker(),
                    history.getAge(),
                    history.getSalary(),
                    history.getStatus(),
                    history.getFormattedDate());

        }
    }

    public void displayAllWorker() {
        if (listWorker.isEmpty()) {
            System.out.println("No doctors available.");
            return;
        }

        System.out.printf("%-10s %-20s %-20s %-15s %-15s\n", "ID", "Name", "Age", "Salary", "Location");
        for (Worker worker : listWorker) {
            System.out.printf("%-10s %-20s %-20d %-15d %-15s\n",
                    worker.getId(),
                    worker.getNameWorker(),
                    worker.getAge(),
                    worker.getSalary(),
                    worker.getWorkLocation()
            );

        }
    }

    public void initSampleworkers() {
        listWorker.add(new Worker("W001", "John Doe", 29, 50000, "New York"));
        listWorker.add(new Worker("W002", "Jane Smith", 34, 60000, "California"));
        listWorker.add(new Worker("W003", "Michael Brown", 40, 70000, "Texas"));
        listWorker.add(new Worker("W004", "Emily Davis", 25, 55000, "Florida"));
        listWorker.add(new Worker("W005", "David Wilson", 31, 65000, "Washington"));
    }
}
