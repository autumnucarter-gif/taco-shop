package com.pluralsight.application;

import com.pluralsight.model.Order;

import java.io.File;

public class ReceiptFileManager {

    public void saveReceipt(Order order) {
        File folder = new File("receipts");
        if (!folder.exists()) {
            folder.mkdir();
        }

    }
}
