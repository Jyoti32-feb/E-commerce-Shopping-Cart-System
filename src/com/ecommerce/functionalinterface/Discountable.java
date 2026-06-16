package com.ecommerce.functionalinterface;

import com.ecommerce.model.Product;

@FunctionalInterface
public interface Discountable {
    double applyDiscount(Product product);
}
