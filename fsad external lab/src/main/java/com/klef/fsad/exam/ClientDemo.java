package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

import java.util.Date;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory factory = new Configuration()
                .configure("hibernate.cfg.xml")
                .addAnnotatedClass(Course.class)
                .buildSessionFactory();

        Session session = factory.getCurrentSession();

        try {
            // Insert
            Course course = new Course("Java", "Hibernate Course", new Date(), "Active");

            session.beginTransaction();
            session.save(course);
            session.getTransaction().commit();

            int id = course.getId();
            System.out.println("Inserted ID: " + id);

            // Fetch
            session = factory.getCurrentSession();
            session.beginTransaction();

            Course fetched = session.get(Course.class, id);
            System.out.println("Course Name: " + fetched.getName());

            session.getTransaction().commit();

        } finally {
            factory.close();
        }
    }
}
