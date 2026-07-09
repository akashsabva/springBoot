package com.codewithsky.store;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

//@Service
public class OrderService {

    private final PaymentService paymentService;

    /*@Autowired*/
    public OrderService(/*@Qualifier("paypal") */PaymentService paymentService) {
        this.paymentService = paymentService;
        System.out.println("ORDER SERVICE CONSTRUCTOR");
    }

    @PostConstruct
    public void init() {
        System.out.println("ORDER SERVICE POSTCONSTRUCT");
    }

    @PreDestroy
    public void cleanup() {
        System.out.println("ORDER SERVICE PREDESTROY");
    }

    public void placeOrder() {
//        var paymentService = new JuspayPaymentService();
        paymentService.processPayment(10.00);
    }

//    public void setPaymentService(PaymentService paymentService) {
//        this.paymentService = paymentService;
//    }
}
