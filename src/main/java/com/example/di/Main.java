package com.example.di;

import com.example.di.config.AppConfig;
import com.example.di.model.Student;
import com.example.di.service.RegistrationService;
import com.example.di.service.ReminderService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

    public static void main(String[] args) {
        // The IoC container creates all beans and injects their dependencies
        try (var context = new AnnotationConfigApplicationContext(AppConfig.class)) {
            RegistrationService registration = context.getBean(RegistrationService.class);
            ReminderService reminder = context.getBean(ReminderService.class);

            System.out.println(registration.register(new Student("Amina", "amina@example.com")));
            System.out.println(reminder.remind("+256 700 000000"));
        }
    }
}
