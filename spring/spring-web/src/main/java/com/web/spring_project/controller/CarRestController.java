package com.web.spring_project.controller;

import com.web.spring_project.classes.Car;
import com.web.spring_project.services.CarService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cars")
@RequiredArgsConstructor
public class CarRestController {

    private final CarService carService;

    @PostMapping
    public void addCar(@RequestBody Car car){
        carService.addCar(car);
    }
    @GetMapping
    public List<Car> getAllCars(){
        return carService.getAllCars();
    }

    @PutMapping
    public void updateCar( @RequestBody Car car){
        carService.updateCar(car);
    }
    @DeleteMapping("/{id}")
    public void deleteCar(@PathVariable Long id){
        carService.deleteCar(id);
    }
}
