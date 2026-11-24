package com.book.spring_project.lesson57;

import com.book.spring_project.lesson55.Car;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Primary;
import org.springframework.context.annotation.Scope;

@Configuration
public class ConfigClass {//configClass

    @Bean
    @Primary
    public Element getElement(){ //getElement
        return new Element("My Element");
    }
    @Bean
    public Element getElement2(){ //getElement2
        Element element = new Element();
        element.name = "My Element 2";
        return element;
    }



}
