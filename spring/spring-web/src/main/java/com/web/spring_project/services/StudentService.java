package com.web.spring_project.services;

import com.web.spring_project.classes.Student;
import com.web.spring_project.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;
    public List<Student> getAllStudents() {
        return studentRepository.getAllStudents();
    }

}
