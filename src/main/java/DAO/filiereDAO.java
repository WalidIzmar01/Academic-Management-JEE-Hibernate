package DAO;

import model.filiere;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

public class filiereDAO {

    // Add a new filiere to the database
    public boolean addFiliere(filiere filiere) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(filiere); // Save the filiere object to the database
            transaction.commit(); // Commit the transaction
            System.out.println("Filiere added successfully");
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback(); // Rollback in case of error
            }
            e.printStackTrace();
        }
        return false; // Return false if an error occurred
    }

    // Retrieve a list of all filieres
    public List<filiere> getFilieres() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<filiere> query = session.createQuery("FROM filiere", filiere.class); // HQL query
            return query.list(); // Return the list of filieres
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // Return null if no results or error occurs
    }

    // Update an existing filiere in the database
    public boolean updateFiliere(filiere filiere) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(filiere); // Update the filiere object in the database
            transaction.commit(); // Commit the transaction
            System.out.println("Filiere updated successfully");
            return true;
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback(); // Rollback in case of error
            }
            e.printStackTrace();
        }
        return false; // Return false if an error occurred
    }

    // Delete a filiere by its ID
    public boolean deleteFiliere(int id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            filiere filiere = session.get(filiere.class, id); // Fetch the filiere object by its ID
            if (filiere != null) {
                session.delete(filiere); // Delete the filiere object from the database
                transaction.commit(); // Commit the transaction
                System.out.println("Filiere deleted successfully");
                return true;
            }
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback(); // Rollback in case of error
            }
            e.printStackTrace();
        }
        return false; // Return false if no filiere is found or if an error occurred
    }

    // Get a specific filiere by its ID
    public filiere getFiliereById(int id) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            return session.get(filiere.class, id); // Fetch a single filiere object by its ID
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // Return null if no filiere found or error occurred
    }

    // Get a list of filieres based on the department ID
    public List<filiere> getFilieresByDepartementId(int idDepart) {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Corrected HQL query to fetch filieres based on departement ID
            Query<filiere> query = session.createQuery(
                "FROM filiere WHERE departement.id = :idDepart", filiere.class
            );
            query.setParameter("idDepart", idDepart); // Set the parameter for the departement ID
            return query.list(); // Return the list of filieres
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null; // Return null if no results or error occurs
    }
}
