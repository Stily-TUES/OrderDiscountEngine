package org.discount.models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OrderTest {

    private Product coffee;
    private Product tea;
    private Order order;

    @BeforeEach
    void setUp() {
        coffee = new Product(1, "Coffee", 15.0, "USD");
        tea = new Product(2, "Tea", 10.0, "USD");
    }

    @Test
    void calculateTotalWithItems() {
        order = new Order(1, Arrays.asList(coffee, tea, coffee));
        assertEquals(40.0, order.getTotal(), 0.01);
    }

    @Test
    void calculateTotalWithNoItems() {
        order = new Order(1, Collections.emptyList());
        assertEquals(0.0, order.getTotal(), 0.01);
    }

    @Test
    void applyDiscountReducesTotal() {
        order = new Order(1, Arrays.asList(coffee, tea, coffee));
        order.applyDiscount(10.0);
        assertEquals(30.0, order.getTotal(), 0.01);
        assertEquals(10.0, order.getDiscountApplied(), 0.01);
    }

    @Test
    void applyDiscountCannotReduceTotalBelowZero() {
        order = new Order(1, Arrays.asList(coffee, tea));
        order.applyDiscount(50.0);
        assertEquals(0.0, order.getTotal(), 0.01);
    }

    @Test
    void countProductsCorrectly() {
        order = new Order(1, Arrays.asList(coffee, tea, coffee));
        HashMap<Integer, Integer> productCounts = order.getProductCounts();
        assertEquals(2, productCounts.get(coffee.getId()));
        assertEquals(1, productCounts.get(tea.getId()));
        assertTrue(productCounts.containsKey(coffee.getId()));
        assertTrue(productCounts.containsKey(tea.getId()));
    }

    @Test
    void countProductsWithNoItems() {
        order = new Order(1, Collections.emptyList());
        assertTrue(order.getProductCounts().isEmpty());
    }
}