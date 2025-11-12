package com.example.crowdfund;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrowdfundBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(CrowdfundBackendApplication.class, args);
        System.out.println("Crowd");
    }
}
