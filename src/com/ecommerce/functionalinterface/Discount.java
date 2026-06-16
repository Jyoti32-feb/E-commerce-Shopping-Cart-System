package com.ecommerce.functionalinterface;


import com.ecommerce.model.Product;

public class Discount {
    public void giveDiscount(Product product,Discountable d) {
        double finalPrice=d.applyDiscount(product);
        System.out.println("Final Price: "+finalPrice);

    }

}
