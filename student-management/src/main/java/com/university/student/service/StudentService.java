package com.university.student.service;

import com.university.student.model.Student;
import com.university.student.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {
    @Autowired
    private StudentRepository repository;

    public List<Student> getAllStudents() {
        return repository.findAll();
    }

    public void saveStudent(Student student) {
        if (repository.findByEmail(student.getEmail()).isPresent()) {
            throw new RuntimeException("Email already exists!"); // 
        }
        repository.save(student);
    }
}