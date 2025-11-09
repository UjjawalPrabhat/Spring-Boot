package com.example.computerDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Computer {

    @Autowired
    private CPU cpu;

    @Autowired
    private RAM ram;

    @Autowired
    private Storage storage;

    public void boot() {
        cpu.start();
        ram.start();
        storage.start();
        System.out.println("Computer is ready to use!");
    }
}
