package com.example.smartHomeDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class SmartHomeDemoApplication implements CommandLineRunner {

    @Autowired
    private SmartHome smartHome;

	public static void main(String[] args) {
		SpringApplication.run(SmartHomeDemoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        smartHome.start();
    }
}
