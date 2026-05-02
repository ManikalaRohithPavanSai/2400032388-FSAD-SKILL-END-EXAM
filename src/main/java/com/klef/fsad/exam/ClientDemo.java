package com.klef.fsad.exam;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;
import java.util.Date;

public class ClientDemo {
    public static void main(String[] args) {
        Configuration cfg = new Configuration();
        cfg.configure("hibernate.cfg.xml");
        cfg.addAnnotatedClass(Movie.class);
        SessionFactory sf = cfg.buildSessionFactory();
        Session session = sf.openSession();

        // Insert records using persistent object
        session.beginTransaction();
        Movie movie = new Movie("Inception", new Date(), "Released", "Sci-Fi", "Christopher Nolan");
        session.save(movie);
        session.getTransaction().commit();

        // Update fields using HQL with positional parameters
        session.beginTransaction();
        Query query = session.createQuery("update Movie set name=?, status=? where id=?");
        query.setParameter(0, "Inception Updated");
        query.setParameter(1, "Updated");
        query.setParameter(2, movie.getId());
        int result = query.executeUpdate();
        session.getTransaction().commit();

        System.out.println("Updated " + result + " records");

        session.close();
        sf.close();
    }
}