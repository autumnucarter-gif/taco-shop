package com.pluralsight.application;

import com.pluralsight.model.ChipsAndSalsa;
import com.pluralsight.model.Drink;
import com.pluralsight.model.Order;
import com.pluralsight.model.Taco;
import com.pluralsight.tacoshop.Cheese;
import com.pluralsight.tacoshop.Meat;
import com.pluralsight.tacoshop.RegularTopping;
import com.pluralsight.tacoshop.Sauce;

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

        // 3. Covered in Salsa & Queso
        System.out.println("Covered in Salsa & Queso? (Y/N): ");
        boolean covered = scanner.nextLine().trim().equalsIgnoreCase("Y");

        Taco taco = new Taco(shell, size, covered);


        // 4. Add Meats
        boolean addingMeats = true;
        while (addingMeats) {
            System.out.println("\nAdd Meat (0 when done): 1) Carne Asada   2) Al Pastor  3) Carnitas  4) Pollo  5) Chorizo  6) Pescado");
            System.out.println("Choice: ");
            String meatChoice = scanner.nextLine().trim();
            String meatName = switch (meatChoice) {
                case "1" -> "Carne Asada";
                case "2" -> "Al Pastor";
                case "3" -> "Carnitas";
                case "4" -> "Pollo";
                case "5" -> "Chorizo";
                case "6" -> "Pescado";
                default -> null;
            };

            if (meatName == null) {
                addingMeats = false;
            }else {
                System.out.print("Extra " + meatName + "? (Y/N): ");
                boolean extra = scanner.nextLine().trim().equalsIgnoreCase("Y");
                taco.addTopping(new Meat(meatName, extra));
                System.out.println(meatName + " added.");
            }
        }
        // 5. Add Cheese
        boolean addingCheese = true;
        while (addingCheese) {
            System.out.println("\nAdd Cheese (0 when done): 1) Queso Fresco   2) Oaxaca  3) Cotija  4) Cheddar");
            System.out.println("Choice: ");
            String cheeseChoice = scanner.nextLine().trim();
            String cheeseName = switch (cheeseChoice) {
                case "1" -> "Queso Fresco";
                case "2" -> "Oaxaca";
                case "3" -> "Cotija";
                case "4" -> "Cheddar";
                default -> null;
        };
            if (cheeseName == null) {
                addingCheese = false;
            }else {
                System.out.print("Extra " + cheeseName + "? (Y/N): ");
                boolean extra = scanner.nextLine().trim().equalsIgnoreCase("Y");
                taco.addTopping(new Cheese(cheeseName, extra));
                System.out.println(cheeseName + " added.");
            }
        }

        // 6 Add Regular Toppings

        boolean addingTopping = true;
        while (addingTopping) {
            System.out.println("\nAdd Regular Topping (0 when done): 1) Lettuce   2) Cilantro  3) Onions  4) Tomatoes  5) Jalapnenos  6) Rashishes  7) Pico de Gallo  8) Guacamole  9) Corn");
            System.out.println("Choice: ");
            String toppingChoice = scanner.nextLine().trim();
            String toppingName = switch (toppingChoice) {
                case "1" -> "Lettuce";
                case "2" -> "Cilantro";
                case "3" -> "Onions";
                case "4" -> "Tomatoes";
                case "5" -> "Jalapenos";
                case "6" -> "Rashishes";
                case "7" -> "Pico de Gallo";
                case "8" -> "Guacamole";
                case "9" -> "Corn";
                default -> null;
            };
            if (toppingName == null) {
                addingTopping = false;
            } else {
                taco.addTopping(new RegularTopping(toppingName));
                System.out.println(toppingName + " added.");
            }
        }
        // 7. Adding sauce
        boolean addingSauce = true;
        while (addingSauce) {
            System.out.println("\nAdd Sauce (0 when done): 1) Salsa Verde  2) Salsa Roja  3) Chipotle  4) Habanero  5) Mild  6) Extra Hot");
            System.out.println("Choice: ");
            String sauceChoice = scanner.nextLine().trim();
            String sauceName = switch (sauceChoice) {
                case "1" -> "Salsa Verde";
                case "2" -> "Salsa Roja";
                case "3" -> "Chipotle";
                case "4" -> "Habanero";
                case "5" -> "Mild";
                case "6" -> "Extra Hot";
                default -> null;
            };

            if (sauceName == null) {
                addingSauce = false;
            }else {
                taco.addTopping(new Sauce(sauceName));
                System.out.println(sauceName + " added.");
            }
        }
        currentOrder.addItems(taco);
        System.out.println("Taco added to order! ");

    }
    private void processAddDrink() {
        System.out.println("\n---- ADD DRINK ----");
        System.out.println("Select Size: 1) Small  2) Medium  3) Large");
        System.out.println("Choice: ");
        String sizeChoice = scanner.nextLine().trim();
        String size = switch (sizeChoice) {
            case "2" -> "Medium";
            case "3" -> "Large";
            default -> "Small";
        };

        System.out.println("Select Flavor: 1) Horchata  2) Agua de Jamaica  3) Tamarindo  4) Jarritos Lime  5) Cola  6) Water");
        System.out.println("Choice: ");
        String flavorChoice = scanner.nextLine().trim();
        String flavor = switch (flavorChoice) {
            case "1" -> "Horchata";
            case "2" -> "Agua de Jamaica";
            case "3" -> "Tamarindo";
            case "4" -> "Jarritos Lime";
            case "5" -> "Cola";
            default -> "Water";
        };

        currentOrder.addItems(new Drink(size, flavor));
        System.out.println(size + " " + flavor + " added to order!");

    }
    private void processAddChipsAndSalsa() {
        System.out.println("\n---- ADD CHIPS & SALSA ----");
        System.out.println("Select Salsa Type: 1) Salsa Verde  2) Salsa Roja  3) Pico de Gallo  4) Queso  5) Guacamole");
        System.out.println("Choice: ");
        String salsaChoice = scanner.nextLine().trim();
        String salsaType = switch (salsaChoice) {
            case "2" -> "Salsa Roja";
            case "3" -> "Pico de Gallo";
            case "4" -> "Queso";
            case "5" -> "Guacamole";
            default -> "Salsa Verde";
        };

        currentOrder.addItems(new ChipsAndSalsa(salsaType));
        System.out.println("Chips & " + salsaType + " added to order!");
    }
    private boolean processCheckout() {
        if (currentOrder.isEmpty()) {
            System.out.println("\nYour order is empty! Add at least one item before processing to checkout.");
            return false;
        }
        System.out.printf("TOTAL: $%.2f", currentOrder.getTotal());

        System.out.print("\nConfirm order? (Y/N): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {
            ReceiptFileManager fileManager = new ReceiptFileManager();
            fileManager.saveReceipt(currentOrder);
            currentOrder = null;
            return true;
        }else {
            System.out.println("Returing to order screen...");
            return false;
        }
    }
}
