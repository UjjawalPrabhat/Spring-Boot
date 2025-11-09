package com.example.musicPlayerDemo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class MusicPlayerDemoApplication implements CommandLineRunner {

    @Autowired
    private MusicPlayer musicPlayer;

	public static void main(String[] args) {
		SpringApplication.run(MusicPlayerDemoApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        musicPlayer.start();
    }
}
