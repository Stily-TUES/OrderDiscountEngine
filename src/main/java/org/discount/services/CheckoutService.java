package org.discount.services;

import org.discount.discounts.DiscountRule;
import org.discount.models.Order;

import java.util.List;

public class CheckoutService {
    public final List<DiscountRule> discountRules;

    public CheckoutService(List<DiscountRule> discountRules){
        this.discountRules = discountRules;
    }

    public void checkout(Order order){

        double totalDiscount = 0;

        for(DiscountRule rule : discountRules){
            double discount = rule.calculateDiscount(order);
            if(discount > 0){
                totalDiscount += discount;
                System.out.println("Applied " + rule.getDesc() + " (-" + discount + "$)");
            }
        }
        order.applyDiscount(totalDiscount);

        System.out.println("total discount applied: " + order.getDiscountApplied());
        System.out.println("tinal total: " + order.getTotal());
    }

}
