package com.codewithsky.store;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.context.annotation.Scope;

@Configuration
public class AppConfig {

    @Value("${defaultPaymentGateway:juspay}")
    private String paymentGateway;

    @Bean
    public PaymentService juspay() {
        return new JuspayPaymentService();
    }

    @Bean
    public PaymentService paypal() {
        return new PaypalPaymentService();
    }

    @Bean
    @Lazy
//    @Scope("prototype")
    public OrderService orderService() {
        if(paymentGateway.equals("JUSPAY"))
            return new OrderService(juspay());
        return new OrderService(paypal());
    }
}
