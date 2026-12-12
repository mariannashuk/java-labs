package org.example.dao;

import org.example.entity.IngredientInDish;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class IngredientInDishDAO {

    private Session session;

    public IngredientInDishDAO(Session session) {
        this.session = session;
    }

    public void addIngredientInDish(IngredientInDish ingredientInDish){
        Transaction t = null;
        try{
            t = session.beginTransaction();
            session.save(ingredientInDish);
            t.commit();
        }
        catch(HibernateException e){
            e.printStackTrace();
            if(t!=null) t.rollback();
        }
    }

    public void deleteIngredientInDish(IngredientInDish ingredientInDish){
        Transaction t = null;
        try{
            t = session.beginTransaction();
            session.delete(ingredientInDish);
            t.commit();
        }
        catch(HibernateException e){
            e.printStackTrace();
            if(t!=null) t.rollback();
        }
    }

    public void updateIngredientInDish(IngredientInDish ingredientInDish){
        Transaction t = null;
        try{
            t = session.beginTransaction();
            session.update(ingredientInDish);
            t.commit();
        }
        catch(HibernateException e){
            e.printStackTrace();
            if(t!=null) t.rollback();
        }
    }

    public List<IngredientInDish> getAllIngredientsInDishes(){
        List<IngredientInDish> dishes = null;
        try{
            Query query = session.createQuery("from IngredientInDish", IngredientInDish.class);
            dishes = query.list();
        }
        catch(HibernateException e){
            e.printStackTrace();
        }
        return dishes;
    }
}
