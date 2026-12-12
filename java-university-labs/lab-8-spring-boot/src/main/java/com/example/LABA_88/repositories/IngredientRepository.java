package com.example.LABA_88.repositories;

import com.example.LABA_88.entity.Dish;
import com.example.LABA_88.entity.Ingredient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientRepository extends JpaRepository<Ingredient, Long> {

}
