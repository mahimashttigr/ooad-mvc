package com.example.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.model.Student;
import com.example.demo.model.StudentRepository;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public boolean saveStudent(Student student) {
    // Check if email exists
    if (repository.findByEmail(student.getEmail()).isPresent()) {
        return false; // Signal that it's a duplicate
    }
    repository.save(student);
    return true; // Success
}
}