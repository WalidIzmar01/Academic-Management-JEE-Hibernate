package DAO;

import model.departement;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

import java.util.List;

public class departementDAO {

    /**
     * Fetches all departments and their associated filieres.
     * If you want to eagerly fetch filieres, use a JOIN FETCH.
     */
    public List<departement> getDepartments() {
        List<departement> departements = null;
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Fetch all departments and eagerly load filieres
            // Use "JOIN FETCH" to eagerly load filieres if necessary
            Query<departement> query = session.createQuery("FROM departement d LEFT JOIN FETCH d.filieres", departement.class);
            departements = query.list();

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }

        return departements;
    }

    /**
     * Adds a new department to the database.
     */
    public boolean addDepartement(departement departement) {
        Transaction transaction = null;
        boolean isSuccess = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            session.save(departement); // Save the new department
            transaction.commit();
            isSuccess = true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }

        return isSuccess;
    }

    /**
     * Updates an existing department in the database.
     */
    public boolean updateDepartement(departement departement) {
        Transaction transaction = null;
        boolean isSuccess = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            session.update(departement); // Update the department
            transaction.commit();
            isSuccess = true;
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }

        return isSuccess;
    }

    /**
     * Deletes a department by its ID.
     */
    public boolean deleteDepartement(int id) {
        Transaction transaction = null;
        boolean isSuccess = false;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            departement dept = session.get(departement.class, id);
            if (dept != null) {
                session.delete(dept); // Delete the department
                isSuccess = true;
            }

            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }

        return isSuccess;
    }

    /**
     * Fetches a department by its ID, along with its filieres.
     * This method ensures the department's filieres are fetched eagerly.
     */
    public departement getDepartementById(int id) {
        departement dept = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            // Use LEFT JOIN FETCH to fetch filieres along with the department
            Query<departement> query = session.createQuery("FROM departement d LEFT JOIN FETCH d.filieres WHERE d.id = :id", departement.class);
            query.setParameter("id", id);
            dept = query.uniqueResult(); // Fetch only one department with the given ID
        } catch (Exception e) {
            e.printStackTrace();
        }

        return dept;
    }
}
