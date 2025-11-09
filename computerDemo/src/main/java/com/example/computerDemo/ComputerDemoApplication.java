package com.example.computerDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ComputerDemoApplication implements CommandLineRunner {

    @Autowired
    private Computer computer;

	public static void main(String[] args) {
		SpringApplication.run(ComputerDemoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        computer.boot();
    }

}
