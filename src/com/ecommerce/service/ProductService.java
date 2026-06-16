package com.ecommerce.service;

import com.ecommerce.model.Product;
import java.util.*;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class ProductService {
    List<Product> products=new ArrayList<>();
    public void addProduct(Product prod){
        products.add(prod);
    }

    public void removeProduct(int id){
        Iterator<Product> itr=products.iterator();
        while(itr.hasNext()){
            Product prod=itr.next();
            if(prod.getProdid()==id){
                itr.remove();
                System.out.println("removed product "+prod.getProdid());
                return;
            }

        }

    }
    public void displayProducts(){
        products.forEach(System.out::println);
    }

    public void searchProducts(int id){
        products.stream().filter(prod->prod.getProdid()==id).forEach(System.out::println);
    }
    Map<String,List<Product>> map=new HashMap<>();
    public void groupProdbyCategory(){
        for(Product prod:products){
            map.clear();
            if(!map.containsKey(prod.getProdcategory())){
                ArrayList<Product> list=new ArrayList<>();
                list.add(prod);
                map.put(prod.getProdcategory(),list);
            }
            else{
                map.get(prod.getProdcategory()).add(prod);
            }

        }
    }
    Set<String> category=new HashSet<>();
    public void uniqueCategory(){
        for(Product prod:products){
                category.add(prod.getProdcategory());
        }
        System.out.println("All unique category "+category);
    }

    public void filterProducts(Predicate<Product> condition){

       products.stream().filter(condition).forEach(System.out::println);
    }
    public void mapProducts(){
        List<String>prod1=products.stream().map((a)->a.getProdname().toUpperCase()).collect(Collectors.toList());
        System.out.println(prod1);
    }
    public void totalbill(){
        int bill=products.stream().map(Product::getProdprice).reduce(0,Integer::sum);
        System.out.println(bill);

    }
    public void sortByPrice(){
        Comparator<Product> prod=new Comparator<>() {
            @Override
            public int compare(Product o1, Product o2) {
                return Integer.compare(o1.getProdprice(),o2.getProdprice());
            }
        };
        Set<Product> pro=new TreeSet<>(prod);
        pro.addAll(products);
        System.out.println(pro);
    }
   public void sortbyName(){
      Comparator<Product> prod=(o1,o2)->o1.getProdname().compareTo(o2.getProdname());
      Set<Product> pro1=new TreeSet<>(prod);
      pro1.addAll(products);
   }

   public void searchProductByCategory(Predicate<Product> condition){
        products.stream().filter(condition).forEach(System.out::println);
   }

   public void cheapProducts(Predicate<Product> condition){
        products.stream().filter(condition).forEach(System.out::println);
   }




}
