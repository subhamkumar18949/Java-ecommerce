package com.store.service;

import com.store.model.Product;
import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class InventoryManager {
    private static final String FILE_PATH = "data/inventory.txt";
    private Map<String, Product> inventory = new HashMap<>();

    public InventoryManager() {
        loadInventory();
    }

    // File Handling: Reading from file
    private void loadInventory() {
        File file = new File(FILE_PATH);
        if (!file.exists()) {
            createDefaultInventory();
            return;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_PATH))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");
                if (parts.length == 4) {
                    String id = parts[0].trim();
                    String name = parts[1].trim();
                    double price = Double.parseDouble(parts[2].trim());
                    int stock = Integer.parseInt(parts[3].trim());
                    inventory.put(id, new Product(id, name, price, stock));
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading inventory file: " + e.getMessage());
        }
    }

    // Creates sample stock if inventory.txt doesn't exist yet
    private void createDefaultInventory() {
        inventory.put("P101", new Product("P101", "Laptop", 850.00, 10));
        inventory.put("P102", new Product("P102", "Smartphone", 500.00, 15));
        inventory.put("P103", new Product("P103", "Headphones", 75.00, 30));
        saveInventory();
    }

    // File Handling: Writing to file
    public void saveInventory() {
        try (PrintWriter pw = new PrintWriter(new FileWriter(FILE_PATH))) {
            for (Product p : inventory.values()) {
                pw.println(p.toString());
            }
        } catch (IOException e) {
            System.out.println("Error saving inventory file: " + e.getMessage());
        }
    }

    public Map<String, Product> getInventory() { return inventory; }

    public Product getProduct(String id) { return inventory.get(id); }
}