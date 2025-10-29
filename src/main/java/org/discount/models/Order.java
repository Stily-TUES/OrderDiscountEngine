package org.discount.models;

import java.util.HashMap;
import java.util.List;

public class Order {

    private final int id;
    private final List<Product> items;
    private final HashMap<Integer, Integer> productCounts = new HashMap<>();
    private double total = 0;
    private double discountApplied;

    public Order(int id, List<Product> items) {
        this.id = id;
        this.items = items;
        this.total = calculateTotal();
        countProducts();
    }

    public void applyDiscount(double discount) {
        this.discountApplied += discount;
        this.total -= discount;

        if (this.total < 0) {
            this.total = 0;
        }

    }

    private double calculateTotal(){
        double sum = 0;
        for (Product item : items) {
            sum += item.getPrice();
        }
        return sum;
    }

    private void countProducts() {
        for (Product item : items) {
            productCounts.put(item.getId(), productCounts.getOrDefault(item.getId(), 0) + 1);
        }
    }

    public HashMap<Integer, Integer> getProductCounts() {
        return productCounts;
    }

    public int getId() {
        return id;
    }

    public List<Product> getItems() {
        return items;
    }

    public double getTotal() {
        return total;
    }

    public double getDiscountApplied() {
        return discountApplied;
    }
}
