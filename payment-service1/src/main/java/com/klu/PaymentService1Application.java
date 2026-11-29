package com.klu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {
    "com.klu",
    "com.voyagecraft.payment"
})
public class PaymentService1Application {

    public static void main(String[] args) {
        SpringApplication.run(PaymentService1Application.class, args);
    }
}