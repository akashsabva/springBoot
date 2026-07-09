package com.codewithsky.store;

import org.springframework.stereotype.Service;

@Service("sms")
public class SMSNotificationService implements NotificationService {

    @Override
    public void send(String message) {
        System.out.println(message + " message send in SMS.");
    }

    @Override
    public void send(String message, String email) {
        System.out.println("SEND SMS in 2 PARAMS METHOD");
    }
}
