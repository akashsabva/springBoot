package com.codewithsky.store;

public interface NotificationService {
    void send(String message);
    void send(String message, String email);
}
