package com.klef.fsad.exam;

import org.hibernate.*;
import org.hibernate.cfg.Configuration;
import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sf = new Configuration().configure().buildSessionFactory();
        Session session = sf.openSession();
        Transaction tx = session.beginTransaction();

        // Insert
        Vehicle v = new Vehicle();
        v.setName("Honda City");
        v.setDescription("Sedan Car");
        v.setStatus("Available");
        v.setDate(new Date());

        session.save(v);
        System.out.println("Vehicle Inserted");

        // Update
        Vehicle v1 = session.get(Vehicle.class, 1);
        if (v1 != null) {
            v1.setStatus("Sold");
            session.update(v1);
            System.out.println("Vehicle Updated");
        }

        tx.commit();
        session.close();
        sf.close();
    }
}
