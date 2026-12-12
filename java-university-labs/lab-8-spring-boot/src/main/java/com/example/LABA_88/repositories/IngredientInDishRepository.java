package com.example.LABA_88.repositories;

import com.example.LABA_88.entity.Dish;
import com.example.LABA_88.entity.IngredientInDish;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IngredientInDishRepository extends JpaRepository<IngredientInDish, Long> {

}
