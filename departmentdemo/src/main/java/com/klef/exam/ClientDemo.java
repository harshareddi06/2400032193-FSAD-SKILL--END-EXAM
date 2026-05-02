package com.klef.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure()
                .addAnnotatedClass(Department.class)
                .buildSessionFactory();

        Session session = factory.openSession();
        Transaction tx = session.beginTransaction();

        Department d = new Department(
                "CSE",
                "Computer Science",
                "Active",
                new Date()
        );

        session.persist(d);

        tx.commit();

        System.out.println("Department Inserted");

        session.close();
        factory.close();
    }
}