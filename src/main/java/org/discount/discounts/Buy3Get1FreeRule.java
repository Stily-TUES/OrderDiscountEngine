package org.discount.discounts;

import org.discount.models.Order;

public class Buy3Get1FreeRule extends DiscountRule {

    private final String targetProductName;

    public Buy3Get1FreeRule(String targetProductName){
        this.targetProductName = targetProductName;
        this.desc = "Buy 3 get 1 free on " + targetProductName;
    }

    @Override
    public double calculateDiscount(Order order){
        int count = 0;
        double productPrice = 0;

        for(var item : order.getItems()){
            if(item.getName().equals(targetProductName)){
                count++;
                productPrice = item.getPrice();
            }
        }
        if (count >= 4) {
            int freeItems = count / 4;
            return freeItems * productPrice;
        }
        return 0;
    }
}
