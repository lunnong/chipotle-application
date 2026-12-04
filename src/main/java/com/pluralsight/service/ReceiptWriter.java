package com.pluralsight.service;

import com.pluralsight.model.Order;

import java.io.*;
import java.time.format.DateTimeFormatter;

public class ReceiptWriter {

    private static final String SHOP_NAME = "CHIPOTLE MEXICAN GRILL";
    private static final String RECEIPTS_FOLDER = "receipts";
    private static final int WIDTH = 32;

    private static final DateTimeFormatter FILE_NAME_FORMAT =
            DateTimeFormatter.ofPattern("yyyyMMdd-HHmmss");
    private static final DateTimeFormatter HEADER_DATE_FORMAT =
            DateTimeFormatter.ofPattern("MMMM d, yyyy  h:mm a");

    public boolean save(Order order) {
        try {
            File folder = new File(RECEIPTS_FOLDER);
            folder.mkdirs();

            String filename = RECEIPTS_FOLDER + "/"
                    + order.getTimeOrdered().format(FILE_NAME_FORMAT) + ".txt";

            BufferedWriter bw = new BufferedWriter(new FileWriter(filename));
            bw.write(formatReceipt(order));
            bw.close();
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public String formatReceipt(Order order) {
        String divider = "=".repeat(WIDTH);

        return String.join(System.lineSeparator(),
                divider,
                center(SHOP_NAME),
                center(order.getTimeOrdered().format(HEADER_DATE_FORMAT)),
                divider,
                "",
                order.getReceiptText(),
                "",
                divider,
                center("Thank you for your order!"),
                divider,
                "");
    }

    private String center(String text) {
        int padding = Math.max(0, (WIDTH - text.length()) / 2);
        return " ".repeat(padding) + text;
    }
}