package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo 
{
    public static void main(String[] args) 
    {
        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();

        // INSERT
        Transaction tx = session.beginTransaction();

        Vechicle v = new Vechicle();
        v.setName("Car");
        v.setDescription("old  Vehicle");
        v.setDate(new Date());
        v.setStatus("Available");

        session.save(v);
        tx.commit();

        // UPDATE
        tx = session.beginTransaction();

        Vechicle v2 = session.get(Vechicle.class, v.getId());
        v2.setName("newupdated Car");
        v2.setStatus("Sold1");

        session.update(v2);
        tx.commit();

        session.close();
        sf.close();
    }
}