package com.example.LABA_88.entity;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;

import java.io.Serializable;
import java.util.LinkedHashSet;
import java.util.Set;

@Entity
@Table(name = "ingredient")
public class Ingredient implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;

    @Column(name="name")
    private String name;

    @Column(name="fats_per_gram")
    private Double fatsPerGram;

    @Column(name="carb_per_gram")
    private Double carbPerGram;

    @Column(name="protein_per_gram")
    private Double proteinPerGram;

    @JsonIgnore
    @OneToMany(mappedBy = "ingredient", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<IngredientInDish> dishes = new LinkedHashSet<>();

    public Ingredient() {}

    public Ingredient(String name, Double fatsPerGram, Double carbPerGram, Double proteinPerGram) {
        this.name = name;
        this.fatsPerGram = fatsPerGram;
        this.carbPerGram = carbPerGram;
        this.proteinPerGram = proteinPerGram;
    }

    public Ingredient(Long id, String name, Double fatsPerGram, Double carbPerGram, Double proteinPerGram) {
        this.id = id;
        this.name = name;
        this.fatsPerGram = fatsPerGram;
        this.carbPerGram = carbPerGram;
        this.proteinPerGram = proteinPerGram;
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

    public Double getFatsPerGram() {
        return fatsPerGram;
    }

    public void setFatsPerGram(Double fatsPerGram) {
        this.fatsPerGram = fatsPerGram;
    }

    public Double getCarbPerGram() {
        return carbPerGram;
    }

    public void setCarbPerGram(Double carbPerGram) {
        this.carbPerGram = carbPerGram;
    }

    public Double getProteinPerGram() {
        return proteinPerGram;
    }

    public void setProteinPerGram(Double proteinPerGram) {
        this.proteinPerGram = proteinPerGram;
    }

    public Set<IngredientInDish> getDishes() {
        return dishes;
    }

    public void setDishes(Set<IngredientInDish> dishes) {
        this.dishes = dishes;
    }

    @Override
    public String toString() {
        return "\nIngredient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", fatsPerGram=" + fatsPerGram +
                ", carbPerGram=" + carbPerGram +
                ", proteinPerGram=" + proteinPerGram +
                '}';
    }
}
