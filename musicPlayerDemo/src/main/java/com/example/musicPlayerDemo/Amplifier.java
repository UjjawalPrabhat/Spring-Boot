package com.example.musicPlayerDemo;

import org.springframework.stereotype.Component;

@Component
public class Amplifier {

    public void start() {
        System.out.println("Amplifier powered");
    }
}
