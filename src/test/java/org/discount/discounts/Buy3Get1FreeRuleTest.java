package org.discount.discounts;

import org.discount.models.Order;
import org.discount.models.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.Collections;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Buy3Get1FreeRuleTest {

    private Buy3Get1FreeRule buy3Get1FreeRule;

    @BeforeEach
    void setUp() {
        buy3Get1FreeRule = new Buy3Get1FreeRule("Coffee");
    }

    @Test
    void calculateDiscountWithEligibleItems() {
        Product coffee = new Product(1, "Coffee", 15.0, "USD");
        Order order = new Order(1, Arrays.asList(
                coffee, coffee, coffee, coffee, coffee
        ));

        double discount = buy3Get1FreeRule.calculateDiscount(order);
        assertEquals(15.0, discount, 0.01);
    }

    @Test
    void calculateDiscountWithIneligibleItems() {
        Product coffee = new Product(1, "Coffee", 15.0, "USD");
        Order order = new Order(1, Arrays.asList(
                coffee, coffee, coffee
        ));

        double discount = buy3Get1FreeRule.calculateDiscount(order);
        assertEquals(0.0, discount, 0.01);
    }

    @Test
    void calculateDiscountWithNoMatchingItems() {
        Product tea = new Product(2, "Tea", 10.0, "USD");
        Order order = new Order(1, Arrays.asList(
                tea, tea, tea, tea
        ));

        double discount = buy3Get1FreeRule.calculateDiscount(order);
        assertEquals(0.0, discount, 0.01);
    }

    @Test
    void calculateDiscountWithEmptyOrder() {
        Order order = new Order(1, Collections.emptyList());

        double discount = buy3Get1FreeRule.calculateDiscount(order);
        assertEquals(0.0, discount, 0.01);
    }
}