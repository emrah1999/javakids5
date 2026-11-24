package com.book.spring_project.lesson57;

import com.book.spring_project.SpringProjectApplication;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class Main {

    public static void main(String[] args) {
        ApplicationContext contexts = SpringApplication.run(SpringProjectApplication.class, args);
        Element element = contexts.getBean(Element.class);
        Element element2 = contexts.getBean(Element.class);
        System.out.println("Element name: " + element.name);
        System.out.println("Element name: " + element2.name);

        Aclass aclass = contexts.getBean(Aclass.class);
        System.out.println("Aclass element name: " + aclass.element.name);
        System.out.println("Aclass port: " + aclass.port);

        String[] beanNames = contexts.getBeanDefinitionNames();
        for (String beanName : beanNames) {
            System.out.println("Bean name: " + beanName);
        }
    }
}
