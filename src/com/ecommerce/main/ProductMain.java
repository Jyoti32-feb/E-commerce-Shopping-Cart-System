package com.ecommerce.main;

import com.ecommerce.functionalinterface.Discount;
import com.ecommerce.model.Product;
import com.ecommerce.service.ProductService;

import java.util.function.Predicate;

public class ProductMain {
    public static void main(String[] args) {
        ProductService productService=new ProductService();
        productService.addProduct(new Product(1,"laptop",60000,"Electronics",4,10));
        productService.addProduct(new Product(2,"mobile",30000,"Electronics",5,10));
        productService.addProduct(new Product(3,"iphone",130000,"Electronics",5,5));
        productService.addProduct(new Product(4,"Functionaldress",20000,"Clothes",5,3));
        productService.addProduct(new Product(5,"dailywear",10000,"Clothes",3,15));
        productService.addProduct(new Product(6,"groceries",2000,"utensils",4,150));

        productService.removeProduct(6);
        productService.displayProducts();
        productService.searchProducts(3);
        productService.groupProdbyCategory();
        productService.uniqueCategory();
        productService.filterProducts(prod->prod.getProdprice()>60000);
        productService.mapProducts();
        productService.totalbill();
        productService.sortByPrice();
        productService.sortbyName();

        Discount dis = new Discount();

        Product product=new Product(1,"laptop",60000,"Electronics",4,10);
        dis.giveDiscount(product, p -> p.getProdprice() * 0.90);


//        productService.searchProductByCategory(p->p.getProdcategory().equalsIgnoreCase("Electronics"));
//        productService.cheapProducts( p->p.getProdprice()<20000);
//
        Predicate<Product> prodCategory=p->p.getProdcategory().equalsIgnoreCase("Electronics");
        Predicate<Product> prodPrice=p->p.getProdprice()>60000;

        System.out.println(prodCategory.and(prodPrice).test(product));



    }
}
