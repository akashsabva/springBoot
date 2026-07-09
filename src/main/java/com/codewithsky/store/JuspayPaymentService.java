package com.codewithsky.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

//@Service("juspay")
//@Primary
public class JuspayPaymentService implements PaymentService {

    @Value("${juspay.apiUrl}")
    private String apiUrl;

    @Override
    public void processPayment(Double amount) {
        System.out.println("JUS PAY and URL is " + apiUrl);
        System.out.println("Amount: " + amount);
    }
}
