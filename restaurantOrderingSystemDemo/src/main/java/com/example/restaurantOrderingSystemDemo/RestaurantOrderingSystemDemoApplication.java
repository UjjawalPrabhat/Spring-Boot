package com.example.restaurantOrderingSystemDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RestaurantOrderingSystemDemoApplication implements CommandLineRunner {

    @Autowired
    private Restaurant restaurant;

	public static void main(String[] args) {
		SpringApplication.run(RestaurantOrderingSystemDemoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        restaurant.open();
    }
}
