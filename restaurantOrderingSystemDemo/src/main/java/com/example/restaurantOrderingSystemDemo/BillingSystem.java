package com.example.restaurantOrderingSystemDemo;

import org.springframework.stereotype.Component;

@Component
public class BillingSystem {

    public void start() {
        System.out.println("Bill generated");
    }
}
