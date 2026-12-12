package com.example.LABA_88.entity;

import jakarta.persistence.*;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
@Table(name = "dish")
public class Dish implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="name")
    private String name;

    @Column(name="type")
    private String type;

    @Column(name="calories")
    private Double calories;

    @Column(name="price")
    private Double price;

    @JsonIgnore
    @OneToMany(mappedBy = "dish", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<IngredientInDish> ingredients = new LinkedHashSet<>();

    /*public void addIngredient(IngredientInDish ingredient){
        this.ingredients.add(ingredient);
        ingredient.getDish().add(this);
    }*/

   /* public void removeIngredient(Long ingredientId){
        IngredientInDish ingredient = this.ingredients.stream().filter(i->i.getId() == ingredientId).findFirst().orElse(null);
        if(ingredient != null){
            this.ingredients.remove(ingredient);
            ingredient.setDish(null);
        }
    }*/

    public Dish() {}

    public Dish(String name, String type, Double calories, Double price) {
        this.name = name;
        this.type = type;
        this.calories = calories;
        this.price = price;
    }

    public Dish(Long id, String name, String type, Double calories, Double price) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.calories = calories;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Double getCalories() {
        return calories;
    }

    public void setCalories(Double calories) {
        this.calories = calories;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public Set<IngredientInDish> getIngredients() {
        return ingredients;
    }

    public void setIngredients(Set<IngredientInDish> ingredients) {
        this.ingredients = ingredients;
    }

    @Override
    public String toString() {
        return "\nDish{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", type='" + type + '\'' +
                ", calories=" + calories +
                ", price=" + price +
                '}';
    }
}
