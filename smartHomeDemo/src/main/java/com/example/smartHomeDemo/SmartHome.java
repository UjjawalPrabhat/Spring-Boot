package com.example.smartHomeDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class SmartHome {

    @Autowired
    private LightSystem lightSystem;

    @Autowired
    private SecuritySystem securitySystem;

    @Autowired
    private Thermostat thermostat;

    public void start() {
        lightSystem.start();
        securitySystem.start();
        thermostat.start();

        System.out.println("Welcome Home...");
    }
}
