package com.example.order.threads;

import com.example.order.processing.InvalidOrderException;
import com.example.order.processing.OrderProcessor;
import com.example.order.processing.Product;
import com.example.order.storage.OrderStorage;

import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class OrderExecutor {
    public static <T extends Product> void processAll(List<OrderProcessor<T>> processors, OrderStorage<T> storage) throws InterruptedException {
        ExecutorService executor = Executors.newFixedThreadPool(3);
        for (OrderProcessor<T> processor : processors) {
            executor.submit(() -> {
                try {
                    storage.add(processor.process());
                } catch (InvalidOrderException e) {
                    System.out.println("Order rejected: " + e.getMessage());
                }
            });
        }
        executor.shutdown();
        executor.awaitTermination(1, TimeUnit.MINUTES);
    }
}
