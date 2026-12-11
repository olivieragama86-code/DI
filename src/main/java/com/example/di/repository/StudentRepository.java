package com.example.di.repository;

import com.example.di.model.Student;
import java.util.List;

public interface StudentRepository {
    void save(Student student);

    List<Student> findAll();
}
