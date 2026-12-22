package com.web.spring_project.services;

import com.web.spring_project.classes.Student;
import com.web.spring_project.repository.StudentRepository;
import com.web.spring_project.response.StudentResponseDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class StudentService {
    private final StudentRepository studentRepository;

    public void saveStudent(Student student) {
        studentRepository.saveStudent(student);
    }
    public StudentResponseDTO getAllStudents() {
       List<Student> students=studentRepository.getAllStudents();
         StudentResponseDTO responseDTO=new StudentResponseDTO();
         responseDTO.setStudents(students);
         responseDTO.setCount(students.size());
         return responseDTO;
    }

    public Student getStudentById(Long id) {
        return studentRepository.getStudentById(id);
    }

    public void deleteStudent(Long id) {
        studentRepository.deleteStudent(id);
    }

    public void updateStudent(Student student) {
        studentRepository.updateStudent(student);
    }

}
