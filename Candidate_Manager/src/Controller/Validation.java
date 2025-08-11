/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import java.util.*;
import java.lang.*;
import java.io.*;

public class Validation {

    Scanner scanner = new Scanner(System.in);
    private static final String PHONE_VALID = "^\\d{10}\\d*$";
    private static final String EMAIL_VALID = "^[A-Za-z0-9.+-_%]+@[A-Za-z.-]+\\.[A-Za-z]{2,4}$";

    public int checkInputIntLimit(String mess, int min, int max) {
        System.out.println(mess);
        while (true) {
            try {
                String input = scanner.nextLine().trim();
                int checkInput = Integer.parseInt(input);
                if (checkInput < min || checkInput > max) {
                    throw new NumberFormatException();
                }
                return checkInput;

            } catch (NumberFormatException e) {
                System.err.println("Invalid Number");
                System.out.println("ReEnter: ");
            }

        }
    }

    public String checkInputString(String mess, String regex) {
        System.out.println(mess);
        while (true) {
            String result = scanner.nextLine();
            if (!result.matches(regex)) {
                System.out.println("please type your string: ");
                continue;
            }
            return result;
        }
    }

    public boolean inputYN(String mess) {
        System.out.println(mess);
        while (true) {
            String result = scanner.nextLine();
            if (result.equals("Y")) {
                return true;
            } else if (result.equals("N")) {
                return false;
            } else {
                System.out.println("Please input Y or N: ");
            }
        }

    }

    public String checkInputGraduationRank(String mess) {
        System.out.println(mess);
        while (true) {
            String result = scanner.nextLine();
            if (result.equalsIgnoreCase("Excellence")
                    || result.equalsIgnoreCase("Good")
                    || result.equalsIgnoreCase("Fair")
                    || result.equalsIgnoreCase("Poor")) {
                return result;
            } else {
                System.err.println("Please input string: Excellence, Good, Fair, Poor");
                System.out.print("Enter again: ");
            }
        }
    }

}
