/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.util.*;
import java.lang.*;
import java.io.*;

public class Validation {

    Scanner sc = new Scanner(System.in);

    public int inputInt(String mess, int min, int max) {
        System.out.println(mess);
        while (true) {
            try {
                int result = Integer.parseInt(sc.nextLine());
                if (result < min || result > max) {
                    System.out.println("Please input between " + min + ", " + max + ": ");
                    continue;
                }
                return result;

            } catch (NumberFormatException e) {
                System.err.println("Invalid Number");
                System.out.println("Please input an integer number: ");
            }
        }
    }

    public String inputString(String mess, String regex) {
        System.out.println(mess);
        while (true) {
            String result = sc.nextLine();
            if (!result.matches(regex)) {
                System.out.println("Please input an possible string: ");
                continue;
            }
            return result;
        }

    }

    public boolean inputYN(String mess) {
        System.out.println(mess);
        while (true) {
            String result = sc.nextLine();
            if (result.equals("Y")) {
                return true;
            } else if (result.equals("N")) {
                return false;
            } else {
                System.out.println("Please input Y or N: ");
            }
        }

    }

    public boolean inputUD(String mess) {
        System.out.println(mess);
        while (true) {
            String result = sc.nextLine();
            if (result.equals("U")) {
                return true;
            } else if (result.equals("D")) {
                return false;
            } else {
                System.out.println("Please input U or D: ");
            }
        }

    }
}
