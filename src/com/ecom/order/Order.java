package com.ecom.order;

import com.ecom.product.Product;

public class Order {
    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }

    Product product;

    public Order(Product product) {
        this.product = product;
    }


    public void createOrder(Product product) {
        Order order = new Order(product);
        System.out.println("Creating order..");
    }
}
