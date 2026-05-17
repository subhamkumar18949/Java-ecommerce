package com.store;

import com.store.model.*;
import com.store.service.*;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.nanoTime() > 0 ? System.in : null); // Fail-safe fallback
        InventoryManager inventoryManager = new InventoryManager();

        System.out.println("--- Welcome to the E-Commerce Console Backend ---");
        System.out.print("Enter your name: ");
        String name = scanner.nextLine();
        System.out.print("Enter your email: ");
        String email = scanner.nextLine();

        Customer customer = new Customer(name, email);
        Cart cart = new Cart(customer);

        while (true) {
            System.out.println("\n=== MAIN MENU ===");
            System.out.println("1. View Products Available");
            System.out.println("2. Add Item to Cart");
            System.out.println("3. View Cart & Checkout");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");
            
            int choice = scanner.nextInt();
            scanner.nextLine(); // Clear buffer

            switch (choice) {
                case 1:
                    System.out.println("\n--- Current Inventory ---");
                    System.out.printf("%-10s %-15s %-10s %-10s\n", "ID", "Name", "Price", "Stock Left");
                    for (Product p : inventoryManager.getInventory().values()) {
                        System.out.printf("%-10s %-15s $%-9.2f %-10d\n", p.getId(), p.getName(), p.getPrice(), p.getStock());
                    }
                    break;

                case 2:
                    System.out.print("\nEnter Product ID to add: ");
                    String id = scanner.nextLine().toUpperCase();
                    Product prod = inventoryManager.getProduct(id);

                    if (prod == null) {
                        System.out.println("❌ Product not found!");
                        break;
                    }

                    System.out.print("Enter quantity: ");
                    int qty = scanner.nextInt();
                    scanner.nextLine(); // Clear trailing newline after numeric input

                    if (qty > prod.getStock()) {
                        System.out.println("❌ Not enough stock available! Current stock: " + prod.getStock());
                    } else if (qty <= 0) {
                        System.out.println("❌ Quantity must be greater than 0.");
                    } else {
                        cart.addItem(prod, qty);
                        prod.setStock(prod.getStock() - qty); // Deduct tentative stock
                        System.out.println("🛒 Added to cart.");
                    }
                    break;

                case 3:
                    if (cart.getItems().isEmpty()) {
                        System.out.println("\n🛒 Your cart is empty.");
                        break;
                    }
                    System.out.println("\n--- Your Current Cart ---");
                    cart.getItems().forEach((p, q) -> System.out.println(p.getName() + " x" + q));
                    System.out.printf("Total Due: $%.2f\n", cart.calculateTotal());
                    
                    System.out.print("Proceed to checkout? (yes/no): ");
                    String ans = scanner.nextLine();
                    if (ans.equalsIgnoreCase("yes")) {
                        // Generate text invoices and log tracking
                        InvoiceEngine.generateInvoice(cart);
                        // Save new stock numbers definitively to database text file
                        inventoryManager.saveInventory();
                        cart.clear(); // Empty local memory cart
                    }
                    break;

                case 4:
                    // Return unpurchased items back to database inventory
                    if (!cart.getItems().isEmpty()) {
                        cart.getItems().forEach((p, q) -> p.setStock(p.getStock() + q));
                        inventoryManager.saveInventory();
                    }
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }
}