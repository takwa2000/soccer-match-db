package com.example.sport.soccer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import org.springframework.boot.autoconfigure.domain.EntityScan;


@SpringBootApplication
@EntityScan(basePackages = "com.example.sport.soccer.models")
public class SoccerApplication {
    public static void main(String[] args) {
        SpringApplication.run(SoccerApplication.class, args);
    }
}

