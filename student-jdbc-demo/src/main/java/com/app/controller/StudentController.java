package com.app.controller;

import com.app.model.Student;
import com.app.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentRepository repo;

    @PostMapping
    public String addStudent(@RequestBody Student student) {
        repo.saveStudent(student);
        return "✅ Student added successfully!";
    }

    @GetMapping
    public List<Student> getAll() {
        return repo.getAllStudents();
    }
}
