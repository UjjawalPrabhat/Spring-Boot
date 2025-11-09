package com.example.musicPlayerDemo;

import org.springframework.stereotype.Component;

@Component
public class Speaker {

    public void start() {
        System.out.println("Speaker connected");
    }
}
