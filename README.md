# TACO SHOP POS System


## Description of the Project

- Taco Shop POS System is an object-oriented console application built for counter staff at a fast-casual taco shop to take and manage customer orders. Users can start a new order, customize tacos by shell, size, meats, cheeses, regular toppings, and sauces, and add drinks or chips and salsa. The application automatically calculates itemized pricing based on taco size and extra toppings, prevents empty orders from checking out, and generates a formatted receipt



## Class Diagram


![Class Diagram](im![](C:\Users\autumncarter\OneDrive - Year Up- BOS\Pluralsight\Class Diagrams\Taco Class Diagram.drawio)ages/class-diagram.png)

## Features

- **Custom Taco Builder:** Choose your shell (*Corn, Flour, Hard Shell, Bowl*), size (*Single, 3 Tacos, Burrito*), optional *Salsa & Queso* topping, and customize with *Meats* (with extra option), *Cheeses* (with extra option), *Regular Toppings*, and *Sauces*.
- **Drinks & Sides:** Add *Small, Medium, or Large* drinks in multiple flavors, plus *Chips & Salsa* with your choice of salsa.
- **Order Validation & Summary:** Prevents checking out with an empty order and displays a formatted itemized summary before confirming.
- **Automated Receipt Generation:** Saves confirmed orders to `receipts/yyyyMMdd-HHmmss.txt` using `BufferedWriter` and `LocalDateTime`
- **Styled Console Interface:** Features an ASCII art banner, ANSI color-coded prompts, Unicode box borders, and animated loading bars.


## User Stories
- As a cashier, I want to start a new order from the main menu, so that I can ring up a customer's items.
- As a cashier, I want to build a custom taco with specific shells, sizes, meats, cheeses, toppings, and sauces, so that every customer gets their exact order and accurate pricing.
- As a cashier, I want to add drinks and chips & salsa to an active order, so that customers can order a complete meal.
- As a cashier, I want to review an itemized order summary and total before confirming checkout, so that I can verify the order with the customer.
- As a store manager, I want every completed order saved as a timestamped receipt file, so that the shop keeps a permanent record of sales.

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.

## Technologies Used

- Java 17
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo



![Main menu]

![One feature in action](images/feat![](C:\Users\autumncarter\OneDrive - Year Up- BOS\Pluralsight\capstones\taco-shop\Screenshot 2026-12-04 004155.png)ure.png)

## A piece of code I am proud of

![Piece of code I'm proud of] (![](C:\Users\autumncarter\OneDrive - Year Up- BOS\Pluralsight\capstones\taco-shop\Screenshot 2026-12-04 004141.png))

```java

```

## Future Work

- Allow customers to remove or edit an item from their order before checking out.
- Add input validation loops so invalid menu numbers prompt the user again instead of defaulting.

## Resources


~~- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
-

## Author


- **Autumn Carter**

## Thanks


- Thank you to my peers and instructor for all the feedback they gave me.