package com.example.myhome.model;import java.io.Serializable;

public class Cart implements Serializable {
    private int id;
    private int qty;
    private Product product;

    public Cart(int id, int qty, Product product) {
        this.id = id;
        this.qty = qty;
        this.product = product;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }

    public Product getProduct() { return product; }
    public void setProduct(Product product) { this.product = product; }
}