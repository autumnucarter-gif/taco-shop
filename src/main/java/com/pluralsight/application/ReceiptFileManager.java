package com.pluralsight.application;

import com.pluralsight.model.Order;
import com.pluralsight.tacoshop.MenuItem;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class ReceiptFileManager {

    public void saveReceipt(Order order) {
        File folder = new File("receipts");
        if (!folder.exists()) {
            folder.mkdir();
        }

        DateTimeFormatter fileFormatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        DateTimeFormatter displayFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        String filename = "receipts/" + order.getOrderTime().format(fileFormatter) + ".txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filename))) {
            writer.write("==========================================");
            writer.newLine();
            writer.write("            TACO SHOP RECEIPT             ");
            writer.newLine();
            writer.write("Date: " + order.getOrderTime().format(displayFormatter));
            writer.newLine();
            writer.write("==========================================");
            writer.newLine();

            for (MenuItem menuItem : order.getItems()) {
                writer.write(String.format("%s - $%.2f", menuItem.getDescription(), menuItem.getPrice()));
                writer.newLine();
            }

            writer.write("------------------------------------------");
            writer.newLine();
            writer.write(String.format("TOTAL: $%.2f", order.getOrderTime()));
            writer.newLine();
            writer.write("==========================================");
            writer.newLine();

            System.out.println("Receipt saved to " + filename);
        } catch (IOException e) {
            System.out.println("Error saving receipt: " + e.getMessage());
        }

    }
}
