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
    public double calculateDiscount(Order order){
        boolean hasA = false; //order.getItems().contains(productA)
        boolean hasB = false;
        for(var item : order.getItems()){
            if(item.getId() == productA.getId()) hasA = true;
            if(item.getId() == productB.getId()) hasB = true;
        }
        if(hasA && hasB) return order.getTotal() * 0.05;
        return 0;
    }


}
