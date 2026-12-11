package com.example.di.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Service
@Primary // default choice when several MessageService beans exist
public class EmailService implements MessageService {

    @Override
    public String send(String recipient, String message) {
        return "EMAIL to " + recipient + ": " + message;
    }
}
