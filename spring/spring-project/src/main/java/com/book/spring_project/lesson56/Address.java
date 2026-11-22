package com.book.spring_project.lesson56;

import org.springframework.stereotype.Component;

@Component
public class Address {
    public String addressName;
    public Address() {
        this.addressName = "123 Main St, Anytown, USA";
    }
}
