package com.web.spring_project.controller;

import com.web.spring_project.classes.User;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/users")
public class HelloRestController {
    @GetMapping("/hello")//users/hello
    public String hello(){
        return "Hello, World!";
    }
    @GetMapping("/user") //users/user
    public User getUser(){
        return new User("Emil","emil@gmail.com","Eliyev");
    }

    @GetMapping("/")
    public List<User> getAllUser(){
        List<User> users=new ArrayList<>();
        users.add(new User("dfsdf","Sdfsdf","wet"));
        users.add(new User("dfsdf","Sdfsdf","we"));
        users.add(new User("dfsdf","Sdfsdf","wew"));
        users.add(new User("dfsdf","Sdfsdf","Wwew"));
        return users;
    }
    @GetMapping("/{id}/name/{name}")
    public User getUserById(@PathVariable Long id,@PathVariable String name){
        System.out.println("id: "+id);
        System.out.println("name: "+name);
        return new User("Emil","emil@gmail.com","Eliyev");
    }
    @GetMapping("/filter")
    public List<User> userFilter(
            @RequestParam (required = false) String name,
            @RequestParam String surname,
            @RequestParam String email,
            @RequestParam String phone,
            @RequestParam String address
    ){
        System.out.println("name: "+name);
        System.out.println("surname: "+surname);
        System.out.println("email: "+email);
        System.out.println("phone: "+phone);
        System.out.println("address: "+address);
        List<User> users=new ArrayList<>();
        return users;
    }

    @PostMapping("/add")
    public User addUser(@RequestBody User user){
        System.out.println("name: "+user.getName());
        System.out.println("email: "+user.getEmail());
        System.out.println("surname: "+user.getSurname());
        return user;

    }



}
