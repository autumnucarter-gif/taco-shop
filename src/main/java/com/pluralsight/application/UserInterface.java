package com.pluralsight.application;

import com.pluralsight.model.Order;

import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private Order currentOrder;

    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    public void displayHomeScreen() {
        boolean running = true;

        while (running) {
            System.out.println("\n==== WELCOME TO THE TACO SHOP ====");
            System.out.println("1) New Order ");
            System.out.println("0) Exit ");
            System.out.println(" Select an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    currentOrder = new Order();
                    processOrderScreen();
                    break;
                case "0":
                    System.out.println("Thank you for visiting! Goodbye. ");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again. ");

            }
        }
    }
    private void processOrderScreen() {
        boolean ordering = true;


    }

}
