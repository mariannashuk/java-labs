package org.example.dao;

import org.example.entity.Ingredient;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class IngredientDAO {
    private Session session;

    public IngredientDAO(Session session) {
        this.session = session;
    }

    public void addIngredient(Ingredient ingredient){
        Transaction t = null;
        try{
            t = session.beginTransaction();
            session.save(ingredient);
            t.commit();
        }
        catch(HibernateException e){
            e.printStackTrace();
            if(t!=null) t.rollback();
        }
    }

    public void deleteIngredient(Ingredient ingredient){
        Transaction t = null;
        try{
            t = session.beginTransaction();
            session.delete(ingredient);
            t.commit();
        }
        catch(HibernateException e){
            e.printStackTrace();
            if(t!=null) t.rollback();
        }
    }

    public void updateIngredient(Ingredient ingredient){
        Transaction t = null;
        try{
            t = session.beginTransaction();
            session.update(ingredient);
            t.commit();
        }
        catch(HibernateException e){
            e.printStackTrace();
            if(t!=null) t.rollback();
        }
    }

    public List<Ingredient> getAllIngredients(){
        List<Ingredient> ingredients = null;
        try{
            Query query = session.createQuery("from Ingredient", Ingredient.class);
            ingredients = query.list();
        }
        catch(HibernateException e){
            e.printStackTrace();
        }
        return ingredients;
    }
}
