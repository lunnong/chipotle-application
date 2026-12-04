package com.pluralsight.controller;

import com.pluralsight.service.ReceiptWriter;
import com.pluralsight.model.Order;
import com.pluralsight.model.Product;

public class OrderController {

    private final ReceiptWriter receiptWriter;
    private Order order;

    public OrderController() {
        this.receiptWriter = new ReceiptWriter();
        this.order = null;
    }

    public void startOrder() {
        order = new Order();
    }

    public boolean hasOrder() {
        return order != null;
    }

    public Order getOrder() {
        return order;
    }

    public void addProduct(Product product) {
        order.addProduct(product);
    }

    public boolean removeProduct(Product product) {
        return order != null && order.removeProduct(product);
    }

    public boolean canCheckout() {
        return order != null && order.isValid();
    }

    public String getReceiptPreview() {
        return receiptWriter.formatReceipt(order);
    }

    public boolean confirmOrder() {
        if (!canCheckout()) {
            return false;
        }
        if (!receiptWriter.save(order)) {
            return false;
        }
        order = null;
        return true;
    }

    public void cancelOrder() {
        order = null;
    }
}