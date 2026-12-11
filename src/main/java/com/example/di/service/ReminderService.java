package com.example.di.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

/** SETTER INJECTION, with @Qualifier to choose a specific bean. */
@Service
public class ReminderService {

    private MessageService messageService;

    @Autowired
    public void setMessageService(@Qualifier("smsService") MessageService messageService) {
        this.messageService = messageService;
    }

    public String remind(String phone) {
        return messageService.send(phone, "Your exam starts tomorrow.");
    }
}
