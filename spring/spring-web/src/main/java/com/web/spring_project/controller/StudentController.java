package com.web.spring_project.controller;

import com.web.spring_project.classes.Student;
import com.web.spring_project.services.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/students")
@RequiredArgsConstructor
public class StudentController {
    private final StudentService studentService;
    @GetMapping("/list")
    public List<Student> getAllStudents() {
        return studentService.getAllStudents();
        // Call the service layer to get the list of students
    }
}
