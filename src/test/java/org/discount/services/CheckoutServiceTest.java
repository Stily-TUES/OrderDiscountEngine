package org.discount.services;

import org.discount.discounts.Buy3Get1FreeRule;
import org.discount.discounts.ComboDiscountRule;
import org.discount.discounts.DiscountRule;
import org.discount.discounts.PercentageDiscountRule;
import org.discount.models.Order;
import org.discount.models.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CheckoutServiceTest {

    private CheckoutService checkoutService;

    @BeforeEach
    void setUp() {
        checkoutService = new CheckoutService(List.of());
    }

    @Test
    void checkoutWithMultipleDiscounts() {
        List<DiscountRule> discountRules = Arrays.asList(
                new PercentageDiscountRule(),
                new Buy3Get1FreeRule("Coffee"),
                new ComboDiscountRule(
                        new Product(1, "Coffee", 15.0, "USD"),
                        new Product(2, "Milk", 5.0, "USD")
                )
        );
        checkoutService = new CheckoutService(discountRules);

        List<Product> products = Arrays.asList(
                new Product(1, "Coffee", 15.0, "USD"),
                new Product(2, "Milk", 5.0, "USD"),
                new Product(3, "Coffee", 15.0, "USD"),
                new Product(4, "Coffee", 15.0, "USD"),
                new Product(5, "Coffee", 15.0, "USD")
        );
        Order order = new Order(1, products);

        checkoutService.checkout(order);

        assertEquals(16.0, order.getDiscountApplied(), 0.01);
        assertEquals(49.0, order.getTotal(), 0.01);
    }

    @Test
    void checkoutWithNoDiscounts() {
        List<Product> products = Arrays.asList(
                new Product(1, "Tea", 10.0, "USD"),
                new Product(2, "Juice", 20.0, "USD")
        );
        Order order = new Order(1, products);

        checkoutService.checkout(order);

        assertEquals(0.0, order.getDiscountApplied(), 0.01);
        assertEquals(30.0, order.getTotal(), 0.01);
    }

    @Test
    void checkoutWithEmptyOrder() {
        Order order = new Order(1, List.of());

        checkoutService.checkout(order);

        assertEquals(0.0, order.getDiscountApplied(), 0.01);
        assertEquals(0.0, order.getTotal(), 0.01);
    }
}