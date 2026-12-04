package org.example;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.File;
public class ReceiptManager {
    
    public void saveReceipt(Order order) {
        LocalDateTime now = LocalDateTime.now();
        //Format the current date and time for the receipt filename
        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        File folder = new File("receipts");
        folder.mkdirs();

        String fileName = "receipts/" + now.format(formatter) + ".txt";
        //Write the receipt to file and automatically close the writer
        try (FileWriter writer = new FileWriter(fileName)) {
            writer.write("Taco-Licious Receipt\n");
            DateTimeFormatter receiptFormat =
                    DateTimeFormatter.ofPattern("MM/dd/yyyy  hh:mm a");
           writer.write("Date: " + now.format(receiptFormat) + "\n");
            writer.write("-------------------\n");
            
            for (Product product : order.getProducts()) {
                writer.write(product.getName() + "\n");
                writer.write("Item Price: $" + product.getPrice() + "\n\n");
            }
            writer.write("-----------------------\n");
            writer.write("Total: $" + order.getTotal());
        }catch (IOException e) {
            System.out.println("error saving receipt.");
        }
    }

}
