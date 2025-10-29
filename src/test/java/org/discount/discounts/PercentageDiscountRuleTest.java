package org.discount.discounts;

import org.discount.models.Order;
import org.discount.models.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PercentageDiscountRuleTest {

    private PercentageDiscountRule percentageDiscountRule;

    @BeforeEach
    void setUp() {
        percentageDiscountRule = new PercentageDiscountRule();
    }

    @Test
    void calculateDiscountAboveThreshold() {
        Order order = new Order(1, Arrays.asList(
                new Product(1, "ProductA", 60.0, "USD"),
                new Product(2, "ProductB", 50.0, "USD")
        ));

        double discount = percentageDiscountRule.calculateDiscount(order);
        assertEquals(11.0, discount, 0.01);
    }

    @Test
    void calculateDiscountBelowThreshold() {
        Order order = new Order(1, Arrays.asList(
                new Product(1, "ProductA", 40.0, "USD"),
                new Product(2, "ProductB", 50.0, "USD")
        ));

        double discount = percentageDiscountRule.calculateDiscount(order);
        assertEquals(0.0, discount, 0.01);
    }

    @Test
    void calculateDiscountWithEmptyOrder() {
        Order order = new Order(1, Collections.emptyList());

        double discount = percentageDiscountRule.calculateDiscount(order);
        assertEquals(0.0, discount, 0.01);
    }
}