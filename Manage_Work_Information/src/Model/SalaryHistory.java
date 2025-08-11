/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.*;
import java.lang.*;
import java.io.*;
import java.text.SimpleDateFormat;


public class SalaryHistory {

    private String id;
    private String nameWorker;
    private int age;
    private int salary;
    private String status;
    private Date date;

    public SalaryHistory() {
    }

    public SalaryHistory(String id, String nameWorker, int age, int salary, String status, Date date) {
        this.id = id;
        this.nameWorker = nameWorker;
        this.age = age;
        this.salary = salary;
        this.status = status;
        this.date = date;
    }

    public String getId() {
        return id;
    }

    public String getNameWorker() {
        return nameWorker;
    }

    public int getAge() {
        return age;
    }

    public int getSalary() {
        return salary;
    }

    public String getStatus() {
        return status;
    }

    

    public String getFormattedDate() {
        SimpleDateFormat formatter = new SimpleDateFormat("dd/MM/yyyy");
        return formatter.format(date);
    }

    @Override
    public String toString() {
        return String.format("%-8s %-10s %-5d %-8d %-8s %-12s",
                getId(), getNameWorker(), getAge(), getSalary(), status, getFormattedDate());
    }

}
