/*

 */
package Main;

import Controller.Manager;
import Controller.Validation;
import java.util.*;
import java.lang.*;
import java.io.*;

public class Main {

    public void display() {
        System.out.println("FRUIT SHOP SYSTEM\n"
                + "1.	Create Fruit\n"
                + "2.	Shopping (for buyer)\n"
                + "3.	View orders\n"
                + "4.	Exit");

    }

    public static void main(String[] args) {
        Main main = new Main();
        Manager manager = new Manager();
        Validation validation = new Validation();

        while (true) {
            main.display();

            int option = validation.checkInputInt("Please type your option: ", 1, 5);
            switch (option) {
                case 1:
                    manager.creatFruit();
                    break;
                case 2:
                    manager.shopping();
                    break;
                case 3:
                    manager.viewOrders();
                    break;
                case 4:
                    System.out.println("Exitting...");
                    System.exit(0);
                    break;
            }
        }
    }

}
