package com.examples.dao;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.examples.entity.Product;
import com.examples.util.HibernateUtil;

public class ProductDAO {

    public void saveProduct(Product product) {

        Transaction tx = null;

        try(Session session = HibernateUtil.getSessionFactory().openSession()){

            tx = session.beginTransaction();
            session.save(product);
            tx.commit();

        } catch(Exception e){
            if(tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public Product getProduct(Long id) {

        try(Session session = HibernateUtil.getSessionFactory().openSession()){
            return session.get(Product.class, id);
        }
    }

    public void updateProduct(Long id, double price, int quantity){

        Transaction tx = null;

        try(Session session = HibernateUtil.getSessionFactory().openSession()){

            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);
            product.setPrice(price);
            product.setQuantity(quantity);

            session.update(product);
            tx.commit();

        } catch(Exception e){
            if(tx != null) tx.rollback();
            e.printStackTrace();
        }
    }

    public void deleteProduct(Long id){

        Transaction tx = null;

        try(Session session = HibernateUtil.getSessionFactory().openSession()){

            tx = session.beginTransaction();

            Product product = session.get(Product.class, id);
            session.delete(product);

            tx.commit();

        } catch(Exception e){
            if(tx != null) tx.rollback();
            e.printStackTrace();
        }
    }
}