package org.discount.discounts;

import org.discount.models.Order;
import org.discount.models.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ComboDiscountRuleTest {

    private Product productA;
    private Product productB;
    private ComboDiscountRule comboDiscountRule;

    @BeforeEach
    void setUp() {
        productA = new Product(1, "ProductA", 10.0, "USD");
        productB = new Product(2, "ProductB", 20.0, "USD");
        comboDiscountRule = new ComboDiscountRule(productA, productB);
    }

    @Test
    void calculateDiscountWithValidCombos() {
        Order order = new Order(1, Arrays.asList(
                productA, productA, productB, productB, productB
        ));

        double discount = comboDiscountRule.calculateDiscount(order);
        assertEquals(3.0, discount, 0.01);
    }

    @Test
    void calculateDiscountWithNoCombos() {
        Order order = new Order(1, Arrays.asList(
                productA, productA
        ));

        double discount = comboDiscountRule.calculateDiscount(order);
        assertEquals(0.0, discount, 0.01);
    }

    @Test
    void calculateDiscountWithOneCombo() {
        Order order = new Order(1, Arrays.asList(
                productA, productB
        ));

        double discount = comboDiscountRule.calculateDiscount(order);
        assertEquals(1.5, discount, 0.01);
    }

    @Test
    void calculateDiscountWithEmptyOrder() {
        Order order = new Order(1, Collections.emptyList());

        double discount = comboDiscountRule.calculateDiscount(order);
        assertEquals(0.0, discount, 0.01);
    }

    @Test
    void calculateDiscountWithNoMatchingProducts() {
        Product productC = new Product(3, "ProductC", 15.0, "USD");
        Order order = new Order(1, Arrays.asList(
                productC, productC
        ));

        double discount = comboDiscountRule.calculateDiscount(order);
        assertEquals(0.0, discount, 0.01);
    }
}