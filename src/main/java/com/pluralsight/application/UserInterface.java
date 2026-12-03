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

        while (ordering) {
            System.out.println("\n---- ORDER SCREEN ----");
            System.out.println("1) Add Taco");
            System.out.println("2) Add Drink");
            System.out.println("3) Add Chips & Salsa");
            System.out.println("4) Checkout");
            System.out.println("0) Cancel Order");
            System.out.println(" Select an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    processAddTaco();
                    break;
                case "2":
                    processAddDrink();
                    break;
                case "3":
                    processAddChipsAndSalsa();
                    break;
                case "4":
                    if (processCheckout()) {
                        ordering = false;
                    }
                    break;
                case "0":
                    System.out.println("Order cancelled. ");
                    currentOrder = null;
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again. ");
            }
        }

    }

    private void processAddTaco() {

    }
    private void processAddDrink() {

    }
    private void processAddChipsAndSalsa() {

    }
    private boolean processCheckout() {

    }

}
