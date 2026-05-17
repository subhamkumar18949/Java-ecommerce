package com.store.model;

import java.util.HashMap;
import java.util.Map;

public class Cart {
    private Customer customer;
    // Map to hold Product and the quantity added to cart
    private Map<Product, Integer> items = new HashMap<>();

    public Cart(Customer customer) {
        this.customer = customer;
    }

    public void addItem(Product product, int quantity) {
        items.put(product, items.getOrDefault(product, 0) + quantity);
    }

    public Map<Product, Integer> getItems() { return items; }
    public Customer getCustomer() { return customer; }

    public double calculateTotal() {
        double total = 0;
        for (Map.Entry<Product, Integer> entry : items.entrySet()) {
            total += entry.getKey().getPrice() * entry.getValue();
        }
        return total;
    }

    public void clear() {
        items.clear();
    }
}