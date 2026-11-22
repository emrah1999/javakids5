package com.book.spring_project.lesson56;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class Customer {
    public String name;
//    @Autowired
    //fieal injection
    public Address address;
    public Person person;


    //customer insejction
    public Customer(final Address address,final Person person) {
        this.address = address;
        this.person=person;
        this.name = "John Doe";
    }

    //ssetter insjection
    @Autowired
    public void setAddress(Address address) {
        this.address = address;
    }
}
