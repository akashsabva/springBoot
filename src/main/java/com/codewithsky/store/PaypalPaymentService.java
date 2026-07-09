package com.codewithsky.store;

import org.springframework.stereotype.Service;

//@Service("paypal")
public class PaypalPaymentService implements PaymentService {

    @Override
    public void processPayment(Double amount) {
        System.out.println("PAYPAL");
        System.out.println("Amount: " + amount);
    }
}
