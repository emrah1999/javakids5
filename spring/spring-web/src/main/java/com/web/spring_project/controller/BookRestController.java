package com.web.spring_project.controller;

import com.web.spring_project.classes.Book;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/books")
public class BookRestController {
    @PostMapping
    public Book addBook(@RequestBody Book book){
        return book;
    }
    @GetMapping
    public Book getBooks(){
        return new Book();
    }
    @GetMapping("/one/{name}/name") //api/books/one/323/name
    public Book getBook(@PathVariable Long name){
        return new Book();
    }
    @GetMapping("/filter")//api/books/filter?name=kitab1
    public Book filterBook(@RequestParam(required = false,defaultValue = "AS") String name,
                           @RequestParam(required = false) String author, //nul
                           @RequestParam(required = false) Double price,
                           @RequestParam(required = false) Integer pageSize){
        return new Book();
    }
}
