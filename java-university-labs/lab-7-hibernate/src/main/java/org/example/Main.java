package org.example;

import org.example.dao.DishDAO;
import org.example.dao.IngredientDAO;
import org.example.dao.IngredientInDishDAO;
import org.example.entity.Dish;
import org.example.entity.Ingredient;
import org.example.entity.IngredientInDish;
import org.example.util.HibernateUtil;
import org.hibernate.Session;

import java.util.ArrayList;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Session session = HibernateUtil.getSessionFactory().openSession();
        try{
            IngredientDAO ingredientDAO = new IngredientDAO(session);
            DishDAO dishDAO = new DishDAO(session);
            IngredientInDishDAO ingredientInDishDAO = new IngredientInDishDAO(session);

            Ingredient beet = new Ingredient("Свекла", 0.011, 0.038, 0.031);
            Ingredient potato = new Ingredient("Картофель", 0.005, 0.040, 0.021);
            Ingredient carrot = new Ingredient("Морковь", 0.002, 0.039, 0.011);
            Ingredient meat = new Ingredient("Мясо", 0.25, 0.02, 0.25);
            Ingredient onion = new Ingredient("Лук", 0.03, 0.5, 0.08);

            ingredientDAO.addIngredient(beet);
            ingredientDAO.addIngredient(potato);
            ingredientDAO.addIngredient(carrot);
            ingredientDAO.addIngredient(meat);
            ingredientDAO.addIngredient(onion);

            System.out.println("\nДОБАВЛЕНО В ТАБЛИЦУ dish");
            System.out.println(ingredientDAO.getAllIngredients());

            Dish borsch = new Dish("Борщ", "Суп", 120.0, 12.0);
            Dish potatoPancakes = new Dish("Драники", "Горячее блюдо", 230.0, 15.0);

            dishDAO.addDish(borsch);
            dishDAO.addDish(potatoPancakes);

            System.out.println("\nДОБАВЛЕНО В ТАБЛИЦУ increment");
            System.out.println(dishDAO.getAllDishes());

            ArrayList<IngredientInDish> array = new ArrayList<>();
            IngredientInDish ingredientInDish1 = new IngredientInDish(borsch, beet, 200.0);
            array.add(ingredientInDish1);
            array.add(new IngredientInDish(borsch, potato, 300.0));
            array.add(new IngredientInDish(borsch, carrot, 100.0));
            array.add(new IngredientInDish(borsch, meat, 400.0));
            array.add(new IngredientInDish(borsch, onion, 100.0));
            array.add(new IngredientInDish(potatoPancakes, potato, 500.0));
            array.add(new IngredientInDish(potatoPancakes, meat, 150.0));
            array.add(new IngredientInDish(potatoPancakes, onion, 70.0));

            for(IngredientInDish a : array){ingredientInDishDAO.addIngredientInDish(a);}

            System.out.println("\nДОБАВЛЕНО В ТАБЛИЦУ ingredient_in_dish");
            System.out.println(ingredientInDishDAO.getAllIngredientsInDishes());

            // обновление борща
           // borsch.setName("Борщ белорусский");
           // dishDAO.updateDish(borsch);

            // удаление ингредиента из борща
            //ingredientInDishDAO.deleteIngredientInDish(ingredientInDish1);

            // добавление ингредиента
           // ingredientDAO.addIngredient(new Ingredient("Тыква", 0.009, 0.028, 0.021));
        }
        finally{

            if(session != null){
                session.close();
            }
        }
    }
}