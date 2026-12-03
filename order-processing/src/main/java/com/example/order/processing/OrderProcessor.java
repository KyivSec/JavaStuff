package com.example.order.processing;

import com.example.order.processing.internal.OrderValidator;

public class OrderProcessor<T extends Product> {
    private final T product;

    public OrderProcessor(T product) {
        this.product = product;
    }

    public T process() {
        OrderValidator.validate(product);
        System.out.println("Processing order for: " + product.getName() + " in thread " + Thread.currentThread().getName());
        return product;
    }
}
