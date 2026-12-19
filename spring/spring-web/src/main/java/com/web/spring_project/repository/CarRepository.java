package com.web.spring_project.repository;

import com.web.spring_project.classes.Car;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CarRepository {
    private  List<Car> cars =new ArrayList<>(List.of(
            new Car(1L, "Toyota", "Camry", 25000.0),
            new Car(2L, "Honda", "Accord", 24000.0),
            new Car(3L, "Ford", "Mustang", 30000.0)
    )) ;

    public void addCar(Car car){
        cars.add(car);
    }
    public List<Car> getAllCars(){
        return cars;
    }
    public void delete(Long id){
        cars.removeIf(car -> car.getId().equals(id));
    }
    public void updateCar(Car car){
        for (int i = 0; i < cars.size(); i++) {
            if (cars.get(i).getId().equals(car.getId())) {
                cars.set(i, car);
                return;
            }
        }
    }

}
