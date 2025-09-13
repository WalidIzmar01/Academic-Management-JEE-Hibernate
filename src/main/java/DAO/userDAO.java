package DAO;

import model.Utilisateur;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import util.HibernateUtil;

public class userDAO {

    /**
     * Registers a new user in the database.
     */
    public int register(Utilisateur user) {
        Transaction transaction = null;
        int result = 0;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Save user into the database
            session.save(user);
            transaction.commit();

            result = 1;  // Successful insertion
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }

        return result;
    }

    /**
     * Checks user credentials for login.
     */
    public Utilisateur login(String email, String password) {
        Utilisateur user = null;
        Transaction transaction = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();

            // Query to fetch user by email and password
            String hql = "FROM Utilisateur WHERE email = :email AND password = :password";
            Query<Utilisateur> query = session.createQuery(hql, Utilisateur.class);
            query.setParameter("email", email);
            query.setParameter("password", password);

            // Execute query and fetch the user
            user = query.uniqueResult();
            transaction.commit();

            if (user != null) {
                System.out.println("Login Successful: " + user.getId());
            } else {
                System.out.println("Invalid email or password");
            }
        } catch (Exception e) {
            if (transaction != null) transaction.rollback();
            e.printStackTrace();
        }

        return user;  // Return the user object if found, else return null
    }
}
