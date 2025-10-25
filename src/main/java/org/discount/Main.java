package org.discount;

import org.discount.discounts.Buy3Get1FreeRule;
import org.discount.discounts.ComboDiscountRule;
import org.discount.discounts.DiscountRule;
import org.discount.discounts.PercentageDiscountRule;
import org.discount.models.Order;
import org.discount.models.Product;
import org.discount.services.CheckoutService;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Product> products = Arrays.asList(
                new Product(1, "Coffee", 15, "USD"),
                new Product(2, "Milk", 5, "USD"),
                new Product(3, "Coffee", 15, "USD"),
                new Product(4, "Coffee", 15, "USD"),
                new Product(5, "Coffee", 15, "USD")
        );
        Order order = new Order(1, products);

        List<DiscountRule> rules = Arrays.asList(
                new PercentageDiscountRule(),
                new Buy3Get1FreeRule("Coffee"),
                new ComboDiscountRule(products.get(2), products.get(1)) // coffee and milk
        );

        CheckoutService checkoutService = new CheckoutService(rules);
        checkoutService.checkout(order);
    }
}