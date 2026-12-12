package com.example.LABA_88.controllers;

import com.example.LABA_88.entity.Ingredient;
import com.example.LABA_88.entity.IngredientInDish;
import com.example.LABA_88.repositories.IngredientInDishRepository;
import com.example.LABA_88.repositories.IngredientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class IngredientInDishController {
    @Autowired
    IngredientInDishRepository ingredientInDishRepository;

    @GetMapping("/ingredientsInDishes")
    public ResponseEntity<List<IngredientInDish>> getAllIngredientsInDishes(){
        List<IngredientInDish> ingredientsInDishes = new ArrayList<>();
        ingredientInDishRepository.findAll().forEach(ingredientsInDishes::add);

        if(ingredientsInDishes.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(ingredientsInDishes, HttpStatus.OK);
    }

    @PostMapping("/ingredientsInDishes")
    public ResponseEntity<IngredientInDish> createIngredientInDish(@RequestBody IngredientInDish ingredientInDish){
        IngredientInDish ingredientInDishReturn = ingredientInDishRepository.save(new IngredientInDish(ingredientInDish.getDish(), ingredientInDish.getIngredient(), ingredientInDish.getGrams()));
        return new ResponseEntity<>(ingredientInDishReturn, HttpStatus.CREATED);
    }

    @PutMapping("/ingredientsInDishes/{id}")
    public ResponseEntity<IngredientInDish> updateIngredientInDish(@PathVariable("id") Long id, @RequestBody IngredientInDish ingredientInDish){
        IngredientInDish ingredientInDishReturn = ingredientInDishRepository.findById(id).orElseThrow(()-> new RuntimeException("Не найдено связи блюда и ингредиента с таким id = " + id));
        ingredientInDishReturn.setDish(ingredientInDish.getDish());
        ingredientInDishReturn.setIngredient(ingredientInDish.getIngredient());
        ingredientInDishReturn.setGrams(ingredientInDish.getGrams());

        return new ResponseEntity<>(ingredientInDishRepository.save(ingredientInDishReturn), HttpStatus.OK);
    }

    @DeleteMapping("/ingredientsInDishes/{id}")
    public ResponseEntity<HttpStatus> deleteIngredientInDish(@PathVariable("id") Long id){
        if (!ingredientInDishRepository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ingredientInDishRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
