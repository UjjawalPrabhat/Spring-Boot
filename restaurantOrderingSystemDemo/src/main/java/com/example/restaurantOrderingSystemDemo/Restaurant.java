package com.example.restaurantOrderingSystemDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Restaurant {

    @Autowired
    private Chef chef;

    @Autowired
    private Waiter waiter;

    @Autowired
    private BillingSystem billingSystem;

    public void open() {
        System.out.println("Restaurant Open");
        waiter.start();
        chef.start();
        billingSystem.start();
    }
}
