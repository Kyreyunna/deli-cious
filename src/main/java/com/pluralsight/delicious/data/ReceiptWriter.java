package com.pluralsight.delicious.data;

import com.pluralsight.delicious.model.Item;
import com.pluralsight.delicious.model.Order;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {
    public boolean save(Order order) {
        LocalDateTime now = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String timeStamp = now.format(formatter);
        String fileName = "receipts/" + timeStamp + ".txt";
//builds the path: the receipts folder, then the timestamp, then .txt.
        try{
            FileWriter fileWriter = new FileWriter(fileName);
            BufferedWriter writer = new BufferedWriter(fileWriter);

        writer.write("DELI-CIOUS RECEIPT");
        writer.newLine();

        for(Item item : order.getItems()) {
            writer.write(item.getDescription() + " $" + item.getPrice());
            writer.newLine();
        }
            writer.write("Total: $" + order.getTotal());
            writer.newLine();

            writer.close();
            return true;
        } catch (IOException e) {
            System.out.println("Error saving the receipt: " + e.getMessage());
            return false;
        }
    }

}

