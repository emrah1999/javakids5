package com.book.spring_project.projectStudent;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class StudentController {
    private List<Student> students =new ArrayList<>(
        List.of(
                new Student(1L,"Rafiq","rafiq@gmail.com"),
                new Student(2L,"Eli","eli@gmail.com")
        )
    );

    @GetMapping("/students")
    public String getStudents(Model model) {
        model.addAttribute("students", students);
        return "students";
    }

    @GetMapping("/delete")
    public String deleteStudent(Long id) {
        students.removeIf(student -> student.getId().equals(id));
        return "redirect:/students";
    }
    @PostMapping("/add")
    public String addStudent(String name,String email) {
        Student student=new Student();
        student.setId((long) (students.size()+1));
        student.setName(name);
        student.setEmail(email);
        students.add(student);
        return "redirect:/students";
    }
}
