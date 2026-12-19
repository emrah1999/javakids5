package com.web.spring_project.services;

import com.web.spring_project.classes.Car;
import com.web.spring_project.repository.CarRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CarService {
    private final CarRepository carRepository;
    public void addCar(Car car){
        carRepository.addCar(car);
    }
    public List<Car> getAllCars(){
        return carRepository.getAllCars();
    }
    public void deleteCar(Long id){
        carRepository.delete(id);
    }
    public void updateCar(Car car){
        carRepository.updateCar(car);
    }
}
