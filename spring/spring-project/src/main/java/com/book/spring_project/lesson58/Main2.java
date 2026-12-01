package com.book.spring_project.lesson58;

import org.apache.commons.logging.Log;
import org.apache.commons.logging.LogFactory;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;


@SpringBootApplication
public class Main2 {
    private static final Log log = LogFactory.getLog(Main2.class);

    public static void main(String[] args) {
        log.info("Starting the Spring Boot application...");
        ApplicationContext context = org.springframework.boot.SpringApplication.run(Main2.class, args);
        Book2 book = context.getBean(Book2.class);
        System.out.println("Book Name: " + book.getName());
        System.out.println("Book Author: " + book.getAuthor());
        System.out.println("Book Publisher: " + book.getPublisher());
        log.info("Spring Boot application has started successfully.");
        log.error("An error occurred while starting the application.");
        Products products= context.getBean(Products.class);
        System.out.println("Product Name: " + products.getName());
        System.out.println(products.toString());
        products.book2();
    }
}
