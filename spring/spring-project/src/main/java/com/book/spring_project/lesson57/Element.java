package com.book.spring_project.lesson57;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
public class Element { //element
    public String name;

    public Element(String name) {
        this.name = name;
        System.out.println("Element created with name: " + name);
    }
    public Element(){
        this.name = "Default Element";
        System.out.println("Element created");
    }
}
