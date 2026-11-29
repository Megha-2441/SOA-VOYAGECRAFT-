package com.klu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(
    scanBasePackages = {
        "com.klu",
        "com.voyagecraft.auth"
    }
)
public class AuthService1Application {

    public static void main(String[] args) {
        SpringApplication.run(
                AuthService1Application.class, args);
    }
}