package com.example.LABA_88.controllers;

import com.example.LABA_88.entity.Dish;
import com.example.LABA_88.repositories.DishRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class DishController {
    @Autowired
    DishRepository dishRepository;

    @GetMapping("/dishes")
    public ResponseEntity<List<Dish>> getAllDishes(){
        List<Dish> dishes = new ArrayList<>();
        dishRepository.findAll().forEach(dishes::add);

        if(dishes.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(dishes, HttpStatus.OK);
    }

    @PostMapping("/dishes")
    public ResponseEntity<Dish> createDish(@RequestBody Dish dish){
        Dish dishReturn = dishRepository.save(new Dish(dish.getName(), dish.getType(), dish.getCalories(), dish.getPrice()));
        return new ResponseEntity<>(dishReturn, HttpStatus.CREATED);
    }

    @PutMapping("/dishes/{id}")
    public ResponseEntity<Dish> updateDish(@PathVariable("id") Long id, @RequestBody Dish dish){
        Dish dishReturn = dishRepository.findById(id).orElseThrow(()-> new RuntimeException("Не найдено блюда с таким id = " + id));
        dishReturn.setName(dish.getName());
        dishReturn.setType(dish.getType());
        dishReturn.setCalories(dish.getCalories());
        dishReturn.setPrice(dish.getPrice());

        return new ResponseEntity<>(dishRepository.save(dishReturn), HttpStatus.OK);
    }

    @DeleteMapping("/dishes/{id}")
    public ResponseEntity<HttpStatus> deleteDish(@PathVariable("id") Long id){
        if (!dishRepository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        dishRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
