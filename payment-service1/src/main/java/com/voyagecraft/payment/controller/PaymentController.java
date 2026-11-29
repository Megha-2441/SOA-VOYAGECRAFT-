
package com.voyagecraft.payment.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping({ "/payments", "/api/payments" })
public class PaymentController {

    // INSTANCE CHECK FOR LOAD BALANCING
    @GetMapping("/instance")
    public String getInstance() {
        return "Request handled by Payment Service1 on port: 8094";
    }

    // PROCESS PAYMENT
    @PostMapping
    public Map<String, Object> processPayment(
            @RequestBody Map<String, Object> payment) {

        return Map.of(
                "message", "Payment processed successfully",
                "transactionId", "TXN1001",
                "status", "SUCCESS",
                "payment", payment
        );
    }
}
