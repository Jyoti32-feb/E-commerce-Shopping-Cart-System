package com.ecommerce.model;

public class Product {
    private int prodid;
    private String prodname;
    private int prodprice;
    private String prodcategory;
    private int prodrating;
    private int prodquantity;


    public Product( int prodid, String prodname, int prodprice, String prodcategory, int prodrating, int prodquantity) {
        this.prodid = prodid;
        this.prodname = prodname;
        this.prodprice = prodprice;
        this.prodcategory = prodcategory;
        this.prodrating = prodrating;
        this.prodquantity = prodquantity;
    }
    public int getProdid() {
        return prodid;
    }
    public void setProdid(int prodid) {
        this.prodid = prodid;
    }
    public String getProdname() {
        return prodname;
    }
    public void setProdname(String prodname) {
        this.prodname = prodname;
    }
    public int getProdprice() {
        return prodprice;
    }
    public void setProdprice(int prodprice) {
        this.prodprice = prodprice;
    }
    public String getProdcategory() {
        return prodcategory;
    }
    public void setProdcategory(String prodcategory) {
        this.prodcategory = prodcategory;
    }
    public int getProdrating() {
        return prodrating;
    }
    public void setProdrating(int prodrating) {
        this.prodrating = prodrating;
    }
    public int getProdquantity() {
        return prodquantity;
    }
    public void setProdquantity(int prodquantity) {
        this.prodquantity = prodquantity;
    }
    @Override
    public String toString() {
        return "\n"+prodid+"  "+prodname+"  "+prodprice+"  "+prodcategory+"  "+prodquantity;
    }
}
