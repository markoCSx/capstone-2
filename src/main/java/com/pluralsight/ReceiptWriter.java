package com.pluralsight;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    //calls Order's getBill method to write it in a .txt file named the datetime it was run
    public static void writeReceipt(Order cart){
        LocalDateTime localDateTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
        String formattedTime = localDateTime.format(formatter);
        try {
            BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter("src/main/receipts/" + formattedTime + ".txt"));
            String line = cart.getBill();
            bufferedWriter.write(line);
            bufferedWriter.close();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
