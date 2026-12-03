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
                    System.out.println("Order canceled. ");
                    currentOrder = null;
                    ordering = false;
                    break;
                default:
                    System.out.println("Invalid option. Please try again. ");
            }
        }

    }

    private void processAddTaco() {
        System.out.println("\n---- BUILD YOUR TACO. ----");

        // 1.Select Shell
        System.out.println("Select shell: 1) Corn   2) Flour  3) Hard shell  4) Bowl");
        System.out.println("Choice: ");
        String shellChoice = scanner.nextLine().trim();
        String shell = switch (shellChoice) {
            case "2" -> "Flour";
            case "3" -> "Hard Shell";
            case "4" -> "Bowl";
            default -> "Corn";
        };

        // 2. Select size
        System.out.println("Select Size: 1) Single  2) 3 Tacos  3) Burrito");
        System.out.println("Choice: ");
        String sizeChoice = scanner.nextLine().trim();
        String size = switch (sizeChoice) {
            case "2" -> "3 Tacos";
            case "3" -> "Burrito";
            default -> "Single";
        };

    }
    private void processAddDrink() {

    }
    private void processAddChipsAndSalsa() {

    }
    private boolean processCheckout() {

    }

}
