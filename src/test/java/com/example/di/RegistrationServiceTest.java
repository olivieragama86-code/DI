package com.example.di;

import com.example.di.model.Student;
import com.example.di.repository.InMemoryStudentRepository;
import com.example.di.service.MessageService;
import com.example.di.service.RegistrationService;
import org.junit.jupiter.api.Test;

import java.time.Clock;
import java.time.Instant;
import java.time.ZoneOffset;

import static org.junit.jupiter.api.Assertions.assertEquals;

class RegistrationServiceTest {

    @Test
    void registersStudentAndSendsMessage() {
        var repository = new InMemoryStudentRepository();
        MessageService fake = (recipient, message) -> recipient + "|" + message;
        Clock fixed = Clock.fixed(Instant.parse("2026-01-15T00:00:00Z"), ZoneOffset.UTC);

        // No Spring container needed: we inject the dependencies ourselves
        var service = new RegistrationService(repository, fake, fixed);
        String result = service.register(new Student("Amina", "a@x.com"));

        assertEquals("a@x.com|Welcome Amina, registered for 2026", result);
        assertEquals(1, repository.findAll().size());
    }
}
