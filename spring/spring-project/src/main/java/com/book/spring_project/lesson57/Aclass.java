package com.book.spring_project.lesson57;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class Aclass {

    @Value("${server.port:8080}")
    public  Integer port;

    @Value("${spring.data.name}")
    public String dataName;

//    @Value("${spring.data.languages}")
//    public List<String> dataLanguage;
//    @Autowired
//    @Qualifier("element")
    public Element element;

    public Aclass(final @Qualifier("getElement2") Element element) {
        this.element = element;
        System.out.println("Aclass created");
    }
}
