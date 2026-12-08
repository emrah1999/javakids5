package com.book.spring_project.lesson58;

import lombok.*;
import org.springframework.stereotype.Component;

@Getter
@Setter
@ToString
@Component
public class Products {
    private String name;
    private Double price;

}
