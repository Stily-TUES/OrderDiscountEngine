package org.discount.discounts;

import org.discount.models.Order;

public class PercentageDiscountRule extends DiscountRule {
    public PercentageDiscountRule(){
        this.desc = "10% off orders above $100";
    }

    @Override
    public double calculateDiscount(Order order){
        if(order.getTotal() > 100){
            return order.getTotal() * 0.10;
        }
        return 0;
    }
}
