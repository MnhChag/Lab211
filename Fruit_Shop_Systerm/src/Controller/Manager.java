/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import Model.Fruit;
import Model.Order;
import java.util.*;
import java.lang.*;
import java.io.*;

public class Manager {

    Validation validation = new Validation();
    public final static String REGEX_SPACE = "^[A-Za-z0-9\\s]+$";
    public final static String REGEX_NO_SPACE = "^[A-Za-z0-9]+$";
    ArrayList<Fruit> listFruit = new ArrayList<>();
    HashMap<String, ArrayList<Order>> orders = new HashMap<>();

    public void creatFruit() {
        while (true) {
            String fruitId = validation.checkInputString("Enter Fruit id: ", REGEX_SPACE);
            Fruit fruitFoundById = codeIsExisted(fruitId);
            if (fruitFoundById == null) {
                String fruitName = validation.checkInputString("Enter name: ", REGEX_SPACE);
                double price = validation.checkInputDouble("Enter price: ", 0, Double.MAX_VALUE);
                int quantity = validation.checkInputInt("Enter quanity: ", 0, Integer.MAX_VALUE);
                String origin = validation.checkInputString("Enter Origin: ", REGEX_SPACE);

                Fruit newFruit = new Fruit(fruitId, fruitName, price, quantity, origin);
                listFruit.add(newFruit);
                System.out.println("Successfully!");
               
            } else {
                System.out.println("Fruit is existed");
                continue;
            }
            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {
                break;
            }
        }
    }

    public Fruit codeIsExisted(String code) {
        for (Fruit fruit : listFruit) {
            if (fruit.getFruitId().equals(code)) {
                return fruit;
            }
        }
        return null;
    }

    public void shopping() {
        ArrayList<Order> cart = new ArrayList<>();

        if (listFruit.isEmpty()) {
            System.out.println("No fruit available.");
            return;
        }

        while (true) {
            System.out.println("\n| Item | Fruit Name | Origin | Price |");
            int item = 1;
            ArrayList<Fruit> available = new ArrayList<>();
            for (Fruit fruit : listFruit) {
                if (fruit.getQuantity() > 0) {
                    System.out.printf("|  %-3d | %-10s | %-6s |  %-3d | %.2f$\n",
                            item, fruit.getFruitName(), fruit.getOrigin(),fruit.getQuantity(), fruit.getPrice());
                    available.add(fruit);
                    item++;
                }
            }

            if (available.isEmpty()) {
                System.out.println("Fruit is not existed");
                return;
            }
            int choice = validation.checkInputInt("Enter your choice: ", 1, available.size());
            Fruit selected = available.get(choice - 1);
            System.out.println("Selected: " + selected.getFruitName());
            int quantity = validation.checkInputInt("Enter your quanity product: ", 1, selected.getQuantity());

            Order yourOrder = new Order(selected.getFruitId(), selected.getFruitName(), quantity, selected.getPrice());
            cart.add(yourOrder);
            selected.setQuantity(selected.getQuantity() - quantity);

            boolean continueOrNo = validation.inputYN("Do you want to continue? (Y or N)");
            if (!continueOrNo) {

                System.out.println("\nProduct | Quantity | Price | Amount");
                double total = 0;
                for (Order order : cart) {
                    double amount = order.getAmount();
                    System.out.printf("%-7s | %-8d | %.2f$ | %.2f$\n",
                            order.getFruitName(), order.getQuantity(), order.getPrice(), amount);
                    total += amount;
                }
                System.out.printf("Total: %.2f$\n", total);

                String nameCustomer = validation.checkInputString("Enter Name Customer: ", REGEX_SPACE);
                orders.put(nameCustomer, cart);

                System.out.println("Thanks");
                return;
            }

        }
    }

    public void viewOrders() {
        if (orders.isEmpty()) {
            System.out.println("No orders yet.");
            return;
        }

        for (Map.Entry<String, ArrayList<Order>> entry : orders.entrySet()) {
            String customerName = entry.getKey();
            ArrayList<Order> cart = entry.getValue();

            System.out.println("Customer: " + customerName);
            System.out.println("Product | Quantity | Price | Amount");

            double total = 0;
            for (Order order : cart) {
                double amount = order.getAmount();
                System.out.printf("%-7s | %-8d | %.2f$ | %.2f$\n",
                        order.getFruitName(), order.getQuantity(), order.getPrice(), amount);
                total += amount;
            }
            System.out.printf("Total: %.2f$\n", total);
            System.out.println();
        }
    }

}
