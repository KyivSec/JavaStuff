package com.example.order.threads;

import com.example.order.processing.Clothing;
import com.example.order.processing.Electronics;
import com.example.order.processing.OrderProcessor;
import com.example.order.processing.Product;
import com.example.order.storage.OrderStorage;
import com.github.javafaker.Faker;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Faker faker = new Faker();
        List<Product> products = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            products.add(Electronics.builder()
                    .name(faker.commerce().productName())
                    .price(faker.number().randomDouble(2, 10, 5000))
                    .brand(faker.company().name())
                    .warrantyMonths(faker.number().numberBetween(6, 36))
                    .build());
            products.add(Clothing.builder()
                    .name(faker.commerce().productName())
                    .price(faker.number().randomDouble(2, 10, 5000))
                    .size(faker.options().option("S", "M", "L", "XL"))
                    .color(faker.color().name())
                    .build());
        }
        products.add(Clothing.builder().name("Broken item").price(0).build());

        List<OrderProcessor<Product>> processors = products.stream()
                .map(OrderProcessor<Product>::new)
                .collect(Collectors.toList());

        OrderStorage<Product> storage = new OrderStorage<>();
        OrderExecutor.processAll(processors, storage);

        System.out.println("\nElectronics orders:");
        storage.getByType(Electronics.class).forEach(System.out::println);
        System.out.println("\nClothing orders:");
        storage.getByType(Clothing.class).forEach(System.out::println);
    }
}
