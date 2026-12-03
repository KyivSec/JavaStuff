package com.example.order.processing;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Electronics implements Product {
    String name;
    double price;
    String brand;
    int warrantyMonths;
}
