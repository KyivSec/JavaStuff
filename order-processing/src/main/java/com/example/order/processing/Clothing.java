package com.example.order.processing;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Clothing implements Product {
    String name;
    double price;
    String size;
    String color;
}
