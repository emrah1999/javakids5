package com.book.spring_project.lesson58;

import lombok.*;
import org.springframework.stereotype.Component;

@Getter
@Setter
@ToString
@Component
@RequiredArgsConstructor
public class Products {
    private String name;
    private Double price;

    private final Book2 book2;

    public void book2(){
        System.out.println("Book2: " + book2.getName());
    }



}
