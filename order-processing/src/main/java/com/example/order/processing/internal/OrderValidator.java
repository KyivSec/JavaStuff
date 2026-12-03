package com.example.order.processing.internal;

import com.example.order.processing.InvalidOrderException;
import com.example.order.processing.Product;

public class OrderValidator {
    public static <T extends Product> void validate(T product) {
        if (product == null) {
            throw new InvalidOrderException("Order has no product");
        }
        if (product.getPrice() <= 0) {
            throw new InvalidOrderException("Invalid price for " + product.getName() + ": " + product.getPrice());
        }
    }
}
