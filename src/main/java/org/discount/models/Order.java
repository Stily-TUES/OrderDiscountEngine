package org.discount.models;

import java.util.List;

public class Order {

    private final int id;
    private final List<Product> items;
    private double total = 0;
    private double discountApplied;

    public Order(int id, List<Product> items) {
        this.id = id;
        this.items = items;
        this.total = calculateTotal();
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
