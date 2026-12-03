package com.example.order.storage;

import com.example.order.processing.Product;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class OrderStorage<T extends Product> {
    private final List<T> orders = Collections.synchronizedList(new ArrayList<>());

    public void add(T product) {
        orders.add(product);
    }

    public List<T> getAll() {
        synchronized (orders) {
            return new ArrayList<>(orders);
        }
    }

    public <S extends T> List<S> getByType(Class<S> type) {
        return getAll().stream()
                .filter(type::isInstance)
                .map(type::cast)
                .collect(Collectors.toList());
    }
}
