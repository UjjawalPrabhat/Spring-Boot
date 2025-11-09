package com.example.robotDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Robot {

    @Autowired
    private Sensor sensor;

    @Autowired
    private AIChip aiChip;

    @Autowired
    private Motor motor;

    public void start() {

        sensor.start();
        aiChip.start();
        motor.start();
        System.out.println("Robot: Hello World");
    }
}
