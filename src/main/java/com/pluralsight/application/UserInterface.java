package com.pluralsight.application;

import com.pluralsight.model.ChipsAndSalsa;
import com.pluralsight.model.Drink;
import com.pluralsight.model.Order;
import com.pluralsight.model.Taco;
import com.pluralsight.tacoshop.Cheese;
import com.pluralsight.tacoshop.Meat;
import com.pluralsight.tacoshop.MenuItem;
import com.pluralsight.tacoshop.RegularTopping;
import com.pluralsight.tacoshop.Sauce;

import java.util.Scanner;

public class UserInterface {
    public static final String RESET = "\u001B[0m";
    public static final String CYAN = "\u001B[36m";
    public static final String YELLOW = "\u001B[33m";
    public static final String GREEN = "\u001B[32m";
    public static final String RED = "\u001B[31m";
    public static final String BOLD = "\u001B[1m";

    private Scanner scanner;
    private Order currentOrder;

    public UserInterface() {
        this.scanner = new Scanner(System.in);
    }

    public void displayHomeScreen() {
        printBanner();
        showLoadingBar("Loading Menu");
        System.out.println(GREEN + " ✔ Menu loaded. \n" + RESET);

        boolean running = true;

        while (running) {
            System.out.println(CYAN + "┌─────────────────────────────┐");
            System.out.println("│  WELCOME TO THE TACO SHOP   │");
            System.out.println("└─────────────────────────────┘" + RESET);
            System.out.println("1) New Order ");
            System.out.println("0) Exit ");
            System.out.println("\nSelect an option: ");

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
                    System.out.println(RED + "Invalid option. Please try again. " + RESET);

            }
        }
    }
    private void processOrderScreen() {
        boolean ordering = true;

        while (ordering) {
            System.out.println(CYAN + "\n┌─────────────────────────────┐");
            System.out.println("│        ORDER SCREEN         │");
            System.out.println("└─────────────────────────────┘" + RESET);
            System.out.println("  1) Add Taco");
            System.out.println("  2) Add Drink");
            System.out.println("  3) Add Chips & Salsa");
            System.out.println("  4) Checkout");
            System.out.println("  0) Cancel Order");
            System.out.println("\nSelect an option: ");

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
                    System.out.println(YELLOW + "Order canceled. " + RESET);
                    currentOrder = null;
                    ordering = false;
                    break;
                default:
                    System.out.println(RED + "Invalid option. Please try again. " + RESET);
            }
        }

    }

    private void processAddTaco() {
        System.out.println(CYAN + "\n┌─────────────────────────────┐");
        System.out.println("│      BUILD YOUR TACO        │");
        System.out.println("└─────────────────────────────┘" + RESET);

        // 1.Select Shell
        System.out.println("Select shell: 1) Corn   2) Flour  3) Hard shell  4) Bowl");
        System.out.print("Choice: ");
        String shellChoice = scanner.nextLine().trim();
        String shell = switch (shellChoice) {
            case "2" -> "Flour";
            case "3" -> "Hard Shell";
            case "4" -> "Bowl";
            default -> "Corn";
        };

        // 2. Select size
        System.out.println("Select Size: 1) Single  2) 3 Tacos  3) Burrito");
        System.out.print("Choice: ");
        String sizeChoice = scanner.nextLine().trim();
        String size = switch (sizeChoice) {
            case "2" -> "3 Tacos";
            case "3" -> "Burrito";
            default -> "Single";
        };

        // 3. Covered in Salsa & Queso
        System.out.print("Covered in Salsa & Queso? (Y/N): ");
        boolean covered = scanner.nextLine().trim().equalsIgnoreCase("Y");

        Taco taco = new Taco(shell, size, covered);


        // 4. Add Meats
        boolean addingMeats = true;
        while (addingMeats) {
            System.out.println("\nAdd Meat (0 when done): 1) Carne Asada   2) Al Pastor  3) Carnitas  4) Pollo  5) Chorizo  6) Pescado");
            System.out.print("Choice: ");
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
                System.out.println(GREEN + meatName + " added." + RESET);
            }
        }
        // 5. Add Cheese
        boolean addingCheese = true;
        while (addingCheese) {
            System.out.println("\nAdd Cheese (0 when done): 1) Queso Fresco   2) Oaxaca  3) Cotija  4) Cheddar");
            System.out.print("Choice: ");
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
                System.out.println(GREEN + cheeseName + " added." + RESET);
            }
        }

        // 6 Add Regular Toppings

        boolean addingTopping = true;
        while (addingTopping) {
            System.out.println("\nAdd Regular Topping (0 when done): 1) Lettuce   2) Cilantro  3) Onions  4) Tomatoes  5) Jalapenos  6) Radishes  7) Pico de Gallo  8) Guacamole  9) Corn");
            System.out.print("Choice: ");
            String toppingChoice = scanner.nextLine().trim();
            String toppingName = switch (toppingChoice) {
                case "1" -> "Lettuce";
                case "2" -> "Cilantro";
                case "3" -> "Onions";
                case "4" -> "Tomatoes";
                case "5" -> "Jalapenos";
                case "6" -> "Radishes";
                case "7" -> "Pico de Gallo";
                case "8" -> "Guacamole";
                case "9" -> "Corn";
                default -> null;
            };
            if (toppingName == null) {
                addingTopping = false;
            } else {
                taco.addTopping(new RegularTopping(toppingName));
                System.out.println(GREEN + toppingName + " added." + RESET);
            }
        }
        // 7. Adding sauce
        boolean addingSauce = true;
        while (addingSauce) {
            System.out.println("\nAdd Sauce (0 when done): 1) Salsa Verde  2) Salsa Roja  3) Chipotle  4) Habanero  5) Mild  6) Extra Hot");
            System.out.print("Choice: ");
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
                System.out.println(GREEN + sauceName + " added." + RESET);
            }
        }
        currentOrder.addItems(taco);
        System.out.println(GREEN + BOLD + "\n✔ Taco added to order! " + RESET);

    }
    private void processAddDrink() {
        System.out.println(CYAN + "\n┌─────────────────────────────┐");
        System.out.println("│          ADD DRINK          │");
        System.out.println("└─────────────────────────────┘" + RESET);
        System.out.println("Select Size: 1) Small  2) Medium  3) Large");
        System.out.print("Choice: ");
        String sizeChoice = scanner.nextLine().trim();
        String size = switch (sizeChoice) {
            case "2" -> "Medium";
            case "3" -> "Large";
            default -> "Small";
        };

        System.out.println("Select Flavor: 1) Horchata  2) Agua de Jamaica  3) Tamarindo  4) Jarritos Lime  5) Cola  6) Water");
        System.out.print("Choice: ");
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
        System.out.println(GREEN + BOLD + "\n✔ " + size + " " + flavor + " added to order!" + RESET);

    }
    private void processAddChipsAndSalsa() {
        System.out.println(CYAN + "\n┌─────────────────────────────┐");
        System.out.println("│      ADD CHIPS & SALSA      │");
        System.out.println("└─────────────────────────────┘" + RESET);
        System.out.println("Select Salsa Type: 1) Salsa Verde  2) Salsa Roja  3) Pico de Gallo  4) Queso  5) Guacamole");
        System.out.print("Choice: ");
        String salsaChoice = scanner.nextLine().trim();
        String salsaType = switch (salsaChoice) {
            case "2" -> "Salsa Roja";
            case "3" -> "Pico de Gallo";
            case "4" -> "Queso";
            case "5" -> "Guacamole";
            default -> "Salsa Verde";
        };

        currentOrder.addItems(new ChipsAndSalsa(salsaType));
        System.out.println(GREEN+ BOLD + "\n✔ Chips & " + salsaType + " added to order!" + RESET);
    }
    private boolean processCheckout() {
        if (currentOrder.isEmpty()) {
            System.out.println(RED + "\nYour order is empty! Add at least one item before proceeding to checkout." + RESET);
            return false;

        }
        System.out.println(CYAN + "\n┌──────────────────────────────────────────┐");
        System.out.println("│               ORDER SUMMARY              │");
        System.out.println("└──────────────────────────────────────────┘" + RESET);
        for (MenuItem item  : currentOrder.getItems()) {
            System.out.printf("%s - $%.2f%n", item.getDescription(), item.getPrice());
        }
        System.out.println("--------------------------------------------");
        System.out.printf(BOLD + "TOTAL: $%.2f%n" + RESET, currentOrder.getTotal());

        System.out.print("\nConfirm order? (Y/N): ");
        String confirm = scanner.nextLine().trim();

        if (confirm.equalsIgnoreCase("Y")) {
            showLoadingBar("Saving Receipt");
            ReceiptFileManager fileManager = new ReceiptFileManager();
            fileManager.saveReceipt(currentOrder);
            System.out.println(GREEN + " Order complete!\n " + RESET);
            currentOrder = null;
            return true;
        }else {
            System.out.println(YELLOW + "Returning to order screen..." + RESET);
            return false;
        }
    }
    private void printBanner() {
        System.out.println(CYAN + BOLD);
        System.out.println("╔══════════════════════════════════════════════════════════════════════════════╗");
        System.out.println("║                                                                              ║");
        System.out.println("║    ████████╗ █████╗  ██████╗ ██████╗    ███████╗██╗  ██╗ ██████╗ ██████╗     ║");
        System.out.println("║    ╚══██╔══╝██╔══██╗██╔════╝██╔═══██╗   ██╔════╝██║  ██║██╔═══██╗██╔══██╗    ║");
        System.out.println("║       ██║   ███████║██║     ██║   ██║   ███████╗███████║██║   ██║██████╔╝    ║");
        System.out.println("║       ██║   ██╔══██║██║     ██║   ██║   ╚════██║██╔══██║██║   ██║██╔═══╝     ║");
        System.out.println("║       ██║   ██║  ██║╚██████╗╚██████╔╝   ███████║██║  ██║╚██████╔╝██║         ║");
        System.out.println("║       ╚═╝   ╚═╝  ╚═╝ ╚═════╝ ╚═════╝    ╚══════╝╚═╝  ╚═╝ ╚═════╝ ╚═╝         ║");
        System.out.println("║                                                                              ║");
        System.out.println("║                          TACO SHOP POS System v1.0                           ║");
        System.out.println("║                                                                              ║");
        System.out.println("╚══════════════════════════════════════════════════════════════════════════════╝" + RESET);

    }
    private void showLoadingBar(String message) {
        System.out.print( message + " ");
        int totalBars = 20;
        for (int i = 0; i <= totalBars; i++) {
            int percent = (i * 100) / totalBars;
            String filled = "█".repeat(i);
            String empty = "░".repeat(totalBars - i);
            System.out.print("\r" + message + " [" + GREEN + filled + RESET + empty + "] " + percent + "%");
            try {
                Thread.sleep(30);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
        System.out.println();
    }
}
