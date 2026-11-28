package com.book.spring_project.lesson58;

import lombok.*;
import org.springframework.stereotype.Component;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@ToString
@Component
public class Products {
    private String name;
    private Double price;

}
