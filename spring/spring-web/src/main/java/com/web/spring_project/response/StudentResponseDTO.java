package com.web.spring_project.response;

import com.web.spring_project.classes.Student;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class StudentResponseDTO {
    private Integer count;
    private List<Student> students;

}
