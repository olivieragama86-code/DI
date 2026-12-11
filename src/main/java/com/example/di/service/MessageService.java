package com.example.di.service;

/** Abstraction: callers depend on this, not on email or SMS. */
public interface MessageService {
    String send(String recipient, String message);
}
