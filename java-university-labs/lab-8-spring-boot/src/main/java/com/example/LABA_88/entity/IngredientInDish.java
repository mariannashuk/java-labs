package com.example.LABA_88.entity;

import jakarta.persistence.*;

import java.io.Serializable;

@Entity
@Table(name = "ingredient_in_dish")
public class IngredientInDish implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @ManyToOne
    @JoinColumn(name = "dish_id")
    private Dish dish;

    @ManyToOne
    @JoinColumn(name = "ingredient_id")
    private Ingredient ingredient;

    @Column(name = "grams")
    private Double grams;

    public IngredientInDish() {}

    public IngredientInDish(Dish dish, Ingredient ingredient, Double grams) {
        this.dish = dish;
        this.ingredient = ingredient;
        this.grams = grams;
    }

    public IngredientInDish(Long id, Dish dish, Ingredient ingredient, Double grams) {
        this.id = id;
        this.dish = dish;
        this.ingredient = ingredient;
        this.grams = grams;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Dish getDish() {
        return dish;
    }

    public void setDish(Dish dish) {
        this.dish = dish;
    }

    public Ingredient getIngredient() {
        return ingredient;
    }

    public void setIngredient(Ingredient ingredient) {
        this.ingredient = ingredient;
    }

    public Double getGrams() {
        return grams;
    }

    public void setGrams(Double grams) {
        this.grams = grams;
    }


    @Override
    public String toString() {
        return "\nIngredientInDish{" +
                "id=" + id +
                ", dish=" + dish +
                ", ingredient=" + ingredient +
                ", grams=" + grams +
                '}';
    }
}
