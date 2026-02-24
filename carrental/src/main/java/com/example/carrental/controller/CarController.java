package com.example.carrental.controller;

import java.util.List;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.carrental.entity.Car;
import com.example.carrental.repository.CarRepository;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cars")
@CrossOrigin(origins="http://localhost:5173")
@RequiredArgsConstructor
public class CarController {

private final CarRepository repo;

@GetMapping
public List<Car> getCars(){
return repo.findAll();
}

@PostMapping
public Car addCar(@RequestBody Car car){
return repo.save(car);
}

@PutMapping("/{id}")
public Car updateCar(@PathVariable Long id,@RequestBody Car car){

car.setId(id);
return repo.save(car);

}

@DeleteMapping("/{id}")
public void deleteCar(@PathVariable Long id){
repo.deleteById(id);
}

}