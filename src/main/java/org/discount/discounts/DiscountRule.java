package org.discount.discounts;

import org.discount.models.Order;

public abstract class DiscountRule {
    protected String desc;

    public abstract double calculateDiscount(Order order);

    public String getDesc() {
        return desc;
    }
}
