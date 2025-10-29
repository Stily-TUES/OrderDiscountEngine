package org.discount.discounts;

import org.discount.models.Order;
import org.discount.models.Product;

public class ComboDiscountRule extends DiscountRule {
    private final Product productA;
    private final Product productB;

    public ComboDiscountRule (Product productA, Product productB){
        this.productA = productA;
        this.productB = productB;
        this.desc = "5% off when buying " + productA.getName() +" and " + productB.getName() + " together";
    }


    @Override
    public double calculateDiscount(Order order) {
        var productCounts = order.getProductCounts();

        int countA = productCounts.getOrDefault(productA.getId(), 0);
        int countB = productCounts.getOrDefault(productB.getId(), 0);

        int pairs = countA > countB ? countB : countA;

        return pairs * (productA.getPrice() + productB.getPrice()) * 0.05;
    }


}
