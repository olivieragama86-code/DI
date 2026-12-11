package com.example.di.service;

import org.springframework.stereotype.Service;

@Service("smsService")
public class SmsService implements MessageService {

    @Override
    public String send(String recipient, String message) {
        return "SMS to " + recipient + ": " + message;
    }
}
