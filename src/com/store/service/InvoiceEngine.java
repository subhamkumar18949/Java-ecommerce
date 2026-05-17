package com.store.service;

import com.store.model.Cart;
import com.store.model.Product;
import java.io.*;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Map;

public class InvoiceEngine {
    private static final String LOG_PATH = "data/sales_history.log";

    public static void generateInvoice(Cart cart) {
        File dataDir = new File("data");
        if (!dataDir.exists() && !dataDir.mkdirs()) {
            System.out.println("Error creating data directory.");
            return;
        }

        long timestamp = System.currentTimeMillis();
        String invoiceId = "INV-" + timestamp;
        String fileName = "data/invoice_" + invoiceId + ".txt";
        String dateStr = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss").format(new Date());

        // 1. Generate unique customer invoice text file
        try (PrintWriter pw = new PrintWriter(new FileWriter(fileName))) {
            pw.println("=========================================");
            pw.println("             E-STORE INVOICE             ");
            pw.println("=========================================");
            pw.println("Invoice ID: " + invoiceId);
            pw.println("Date:       " + dateStr);
            pw.println("Customer:   " + cart.getCustomer().getName());
            pw.println("Email:      " + cart.getCustomer().getEmail());
            pw.println("-----------------------------------------");
            pw.printf("%-15s %-10s %-5s %-10s\n", "Item", "Price", "Qty", "Total");
            pw.println("-----------------------------------------");

            for (Map.Entry<Product, Integer> entry : cart.getItems().entrySet()) {
                Product p = entry.getKey();
                int qty = entry.getValue();
                double itemTotal = p.getPrice() * qty;
                pw.printf("%-15s $%-9.2f %-5d $%-9.2f\n", p.getName(), p.getPrice(), qty, itemTotal);
            }

            pw.println("-----------------------------------------");
            pw.printf("GRAND TOTAL:                       $%.2f\n", cart.calculateTotal());
            pw.println("=========================================");
            
            System.out.println("\n🎉 Success! Invoice generated: " + fileName);
        } catch (IOException e) {
            System.out.println("Error generating invoice file: " + e.getMessage());
        }

        // 2. File Handling: Append summary to master audit history log
        try (PrintWriter logWriter = new PrintWriter(new FileWriter(LOG_PATH, true))) {
            logWriter.printf("[%s] ID: %s | Customer: %s | Total: $%.2f\n", 
                    dateStr, invoiceId, cart.getCustomer().getName(), cart.calculateTotal());
        } catch (IOException e) {
            System.out.println("Error updating sales log: " + e.getMessage());
        }
    }
}