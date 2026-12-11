package com.example.di.service;

import com.example.di.model.Student;
import com.example.di.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.Clock;
import java.time.Year;

/** CONSTRUCTOR INJECTION (recommended for mandatory dependencies). */
@Service
public class RegistrationService {

    private final StudentRepository repository;
    private final MessageService messageService;
    private final Clock clock;

    // No @Autowired needed: the class has only one constructor.
    public RegistrationService(StudentRepository repository,
                               MessageService messageService,
                               Clock clock) {
        this.repository = repository;
        this.messageService = messageService;
        this.clock = clock;
    }

    public String register(Student student) {
        repository.save(student);
        return messageService.send(student.contact(),
                "Welcome " + student.name() + ", registered for " + Year.now(clock));
    }
}
