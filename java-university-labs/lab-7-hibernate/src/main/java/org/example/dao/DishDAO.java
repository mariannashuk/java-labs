package org.example.dao;

import org.example.entity.Dish;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

import java.util.List;

public class DishDAO {

    private Session session;

    public DishDAO(Session session) {
        this.session = session;
    }

    public void addDish(Dish dish){
        Transaction t = null;
        try{
            t = session.beginTransaction();
            session.save(dish);
            t.commit();
        }
        catch(HibernateException e){
            e.printStackTrace();
            if(t!=null) t.rollback();
        }
    }

    public void deleteDish(Dish dish){
        Transaction t = null;
        try{
            t = session.beginTransaction();
            session.delete(dish);
            t.commit();
        }
        catch(HibernateException e){
            e.printStackTrace();
            if(t!=null) t.rollback();
        }
    }

    public void updateDish(Dish dish){
        Transaction t = null;
        try{
            t = session.beginTransaction();
            session.update(dish);
            t.commit();
        }
        catch(HibernateException e){
            e.printStackTrace();
            if(t!=null) t.rollback();
        }
    }

    public List<Dish> getAllDishes(){
        List<Dish> dishes = null;
        try{
            Query query = session.createQuery("from Dish", Dish.class);
            dishes = query.list();
        }
        catch(HibernateException e){
            e.printStackTrace();
        }
        return dishes;
    }
}
