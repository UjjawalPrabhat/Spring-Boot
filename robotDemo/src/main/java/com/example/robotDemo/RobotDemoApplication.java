package com.example.robotDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class RobotDemoApplication implements CommandLineRunner {

    @Autowired
    private Robot robot;

	public static void main(String[] args) {
		SpringApplication.run(RobotDemoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        robot.start();
    }
}
