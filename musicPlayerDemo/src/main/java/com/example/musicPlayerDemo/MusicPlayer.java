package com.example.musicPlayerDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MusicPlayer {

    @Autowired
    private Speaker speaker;

    @Autowired
    private Amplifier amplifier;

    @Autowired
    private MediaLibrary mediaLibrary;

    public void start() {
        speaker.start();
        amplifier.start();
        mediaLibrary.start();
        System.out.println("Now playing: Your favorite song \uD83C\uDFB5");
    }
}
