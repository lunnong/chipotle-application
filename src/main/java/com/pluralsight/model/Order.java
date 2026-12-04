package com.pluralsight.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class Order {

    private final List<Product> products;
    private final LocalDateTime timeOrdered;

    public Order() {
        this.products = new ArrayList<>();
        this.timeOrdered = LocalDateTime.now();
    }

    public LocalDateTime getTimeOrdered() {
        return timeOrdered;
    }

    public List<Product> getProducts() {
        return Collections.unmodifiableList(products);
    }

    public void addProduct(Product product) {
        products.add(product);
    }

    public boolean removeProduct(Product product) {
        return products.remove(product);
    }

    public double getTotal() {
        return products.stream()
                .mapToDouble(Product::getPrice)
                .sum();
    }

    public boolean isValid() {
        return products.stream().anyMatch(p -> p.getPrice() > 0);
    }

    public String getReceiptText() {
        String newLine = System.lineSeparator();

        String body = products.stream()
                .map(Product::getReceiptText)
                .collect(Collectors.joining(newLine));

        return body + newLine + newLine + String.format("Total: %.2f", getTotal());
    }
}