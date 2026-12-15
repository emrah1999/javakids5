package com.web.spring_project.controller;

import com.web.spring_project.classes.Book;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/books")
public class BookRestController {
    @PostMapping("/add")
    public Book addBook(@RequestBody Book book){
        return book;
    }
    @GetMapping("/")
    public Book getBook(){
        return new Book();
    }
}
