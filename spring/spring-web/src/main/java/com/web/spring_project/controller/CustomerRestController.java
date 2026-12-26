package com.web.spring_project.controller;

import com.web.spring_project.entity.CustomerEntity;
import com.web.spring_project.request.CustomerAddDTO;
import com.web.spring_project.services.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/customers")
@RequiredArgsConstructor
public class CustomerRestController {
    private final CustomerService customerService;
    @PostMapping
    @ResponseStatus(code = org.springframework.http.HttpStatus.CREATED)
    public void save(@RequestBody CustomerAddDTO request){
        customerService.save(request);
    }

    @PutMapping("/{id}")
    public void update(@PathVariable Long id, @RequestBody CustomerAddDTO request){
        customerService.update(id,request);
    }

    @GetMapping("/{id}")
    public CustomerEntity findById(@PathVariable Long id){
        return customerService.findById(id);
    }

    @GetMapping
    public List<CustomerEntity> findAll(){
        return customerService.findAll();
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(code = org.springframework.http.HttpStatus.NO_CONTENT)
    public void deleteById(@PathVariable Long id){
        customerService.deleteById(id);
    }
}
