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

    public int checkInputInt(String mess, int min, int max) {
        System.out.println(mess);
        int result = 0;
        do {
            try {
                result = Integer.parseInt(sc.nextLine().trim());
                if (result < min || result > max) {
                    throw new NumberFormatException();
                }

            } catch (NumberFormatException e) {
                System.err.println("Invalid Number");
                System.out.println("Please input an integer number: ");
            }
        }while(result < min || result > max);
        return result;
    }
    
    public double  checkInputDouble(String mess, double min, double max) {
        System.out.println(mess);
        double result = 0;
        do {
            try {
                result = Double.parseDouble(sc.nextLine().trim());
                if (result < min || result > max) {
                    throw new NumberFormatException();
                   
                }

            } catch (NumberFormatException e) {
                System.err.println("Invalid Number");
                System.out.println("Please input an integer number: ");
            }
        }while(result < min || result > max);
        return result;
    }

    public String checkInputString(String mess, String regex) {
        System.out.println(mess);
        while (true) {
            String result = sc.nextLine().trim();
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
            if (result.equalsIgnoreCase("Y")) {
                return true;
            } else if (result.equalsIgnoreCase("N")) {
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
            if (result.equalsIgnoreCase("U")) {
                return true;
            } else if (result.equalsIgnoreCase("D")) {
                return false;
            } else {
                System.out.println("Please input U or D: ");
            }
        }

    }
}
