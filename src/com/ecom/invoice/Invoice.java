package com.ecom.invoice;

import com.ecom.order.Order;

public class Invoice {
    double total;
    int quantity;

    public Invoice(Order order) {
        this.total = order.getProduct().getPrice() * order.getProduct().getQuantity();
    }
    public void generateInvoice(Invoice invoice) {
        System.out.println("Generating invoice..");
    }
}
