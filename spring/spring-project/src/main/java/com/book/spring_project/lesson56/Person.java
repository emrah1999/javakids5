package com.book.spring_project.lesson56;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import org.springframework.stereotype.Component;

@Component
public class Person {

    public String name;

    public Person() {
        System.out.println("Person bean is created");
        this.name = "Jane Doe";
    }

    @PostConstruct
    public void init() {
        System.out.println("Person bean is initialized");
    }

    @PreDestroy
    public void destroy() {
        System.out.println("Person bean is destroyed");
    }
}
