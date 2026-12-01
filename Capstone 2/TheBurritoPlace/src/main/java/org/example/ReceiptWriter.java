package org.example;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.format.DateTimeFormatter;

// Saves a confirmed order as a text file in the "receipts" folder.
// File name is the order time, for example receipts/20261130-121523.txt
public class ReceiptWriter {
    private static final String RECEIPTS_FOLDER = "receipts";
    private static final DateTimeFormatter FILE_NAME_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");

    // Returns true if the receipt was saved, false if something went wrong.
    public boolean save(Order order) {
        File folder = new File(RECEIPTS_FOLDER);
        if (!folder.exists()) {
            folder.mkdirs();
        }

        String fileName = order.getOrderTime().format(FILE_NAME_FORMAT) + ".txt";
        File receiptFile = new File(folder, fileName);

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(receiptFile))) {
            writer.write("========================================\n");
            writer.write("           THE BURRITO PLACE\n");
            writer.write("========================================\n");
            writer.write(order.getDetails());
            writer.write("\n\nPlease enjoy your burrito. Everything is fine.\n");
            return true;
        } catch (IOException e) {
            System.out.println("Could not save receipt: " + e.getMessage());
            return false;
        }
    }
}
