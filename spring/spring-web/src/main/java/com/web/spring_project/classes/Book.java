package com.web.spring_project.classes;

import lombok.Data;

@Data
public class Book {
    private  Long id;
    private String name;
    private String author;
    private Double price;
    private Integer pageSize;
}
