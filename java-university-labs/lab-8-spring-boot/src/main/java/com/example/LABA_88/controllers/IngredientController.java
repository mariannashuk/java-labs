package com.example.LABA_88.controllers;

import com.example.LABA_88.entity.Dish;
import com.example.LABA_88.entity.Ingredient;
import com.example.LABA_88.repositories.DishRepository;
import com.example.LABA_88.repositories.IngredientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class IngredientController {
    @Autowired
    IngredientRepository ingredientRepository;

    @GetMapping("/ingredients")
    public ResponseEntity<List<Ingredient>> getAllIngredients(){
        List<Ingredient> ingredients = new ArrayList<>();
        ingredientRepository.findAll().forEach(ingredients::add);

        if(ingredients.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }
        return new ResponseEntity<>(ingredients, HttpStatus.OK);
    }

    @PostMapping("/ingredients")
    public ResponseEntity<Ingredient> createIngredient(@RequestBody Ingredient ingredient){
        Ingredient ingredientReturn = ingredientRepository.save(new Ingredient(ingredient.getName(), ingredient.getFatsPerGram(), ingredient.getFatsPerGram(), ingredient.getProteinPerGram()));
        return new ResponseEntity<>(ingredientReturn, HttpStatus.CREATED);
    }

    @PutMapping("/ingredients/{id}")
    public ResponseEntity<Ingredient> updateIngredient(@PathVariable("id") Long id, @RequestBody Ingredient ingredient){
        Ingredient ingredientReturn = ingredientRepository.findById(id).orElseThrow(()-> new RuntimeException("Не найдено ингредиента с таким id = " + id));
        ingredientReturn.setName(ingredient.getName());
        ingredientReturn.setCarbPerGram(ingredient.getCarbPerGram());
        ingredientReturn.setFatsPerGram(ingredient.getFatsPerGram());
        ingredientReturn.setProteinPerGram(ingredient.getProteinPerGram());

        return new ResponseEntity<>(ingredientRepository.save(ingredientReturn), HttpStatus.OK);
    }

    @DeleteMapping("/ingredients/{id}")
    public ResponseEntity<HttpStatus> deleteIngredient(@PathVariable("id") Long id){
        if (!ingredientRepository.existsById(id)) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        ingredientRepository.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }
}
