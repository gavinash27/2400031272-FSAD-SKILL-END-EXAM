package com.klef.fsad.exam;

import java.util.Date;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;

public class ClientDemo {

    public static void main(String[] args) {

        SessionFactory sessionFactory = HibernateUtil.getSessionFactory();

        try {
            int deleteId = insertShipments(sessionFactory);
            deleteShipmentById(sessionFactory, deleteId);
        } finally {
            sessionFactory.close();
        }
    }

    private static int insertShipments(SessionFactory sessionFactory) {

        Transaction transaction = null;
        int deleteId = 0;

        try (Session session = sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            Shipment s1 = new Shipment("Laptop Shipment", new Date(), "Packed", "Hyderabad", "Delhi");
            Shipment s2 = new Shipment("Book Shipment", new Date(), "In Transit", "Vijayawada", "Chennai");
            Shipment s3 = new Shipment("Mobile Shipment", new Date(), "Delivered", "Mumbai", "Bengaluru");

            session.persist(s1);
            session.persist(s2);
            session.persist(s3);

            transaction.commit();

            deleteId = s2.getId();

            System.out.println("Inserted Successfully");
            System.out.println("Delete ID: " + deleteId);

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }

        return deleteId;
    }

    private static void deleteShipmentById(SessionFactory sessionFactory, int id) {

        Transaction transaction = null;

        try (Session session = sessionFactory.openSession()) {

            transaction = session.beginTransaction();

            Query<?> query = session.createQuery("DELETE FROM Shipment WHERE id = :sid");
            query.setParameter("sid", id);

            int rows = query.executeUpdate();

            transaction.commit();

            System.out.println(rows + " record deleted");

        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }
    }
}
