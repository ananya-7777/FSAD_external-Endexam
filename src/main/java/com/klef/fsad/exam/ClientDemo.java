package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        Delivery d = new Delivery("Laptop", new Date(), "Delivered");
        session.save(d);
        System.out.println("Inserted");

        Query q = session.createQuery("delete from Delivery where id=?1");
        q.setParameter(1,1);

        int n = q.executeUpdate();
        System.out.println(n+" Deleted");

        tx.commit();
        session.close();
        sf.close();
    }
}