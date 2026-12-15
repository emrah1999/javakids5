package com.web.spring_project.repository;

import com.web.spring_project.classes.Student;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class StudentRepository {
    private final List<Student> students =
            List.of(
                    new Student("John", 20),
                    new Student("Jane", 22),
                    new Student("Mike", 21)
            );
    public List<Student> getAllStudents() {
        return new ArrayList<>(students);
    }

}
