package Controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.userDAO;
import model.Utilisateur;

/**
 * Servlet implementation class userServlet
 */
@WebServlet("/register")
public class userServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private userDAO userDAO = new userDAO();
       
    /**
     * @see HttpServlet#HttpServlet
     */
    public userServlet() {
        super();
        // TODO Auto-generated construcr stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
		
		RequestDispatcher dispatcher = request.getRequestDispatcher("/index.jsp");
		dispatcher.forward(request, response);
	}
		
	

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String firstName = request.getParameter("firstName");
		String lastName= request.getParameter("lastName");
		String email= request.getParameter("email");
		String password= request.getParameter("password");
		System.out.println("First Name: " + firstName); // Debugging
		System.out.println("Last Name: " + lastName);  // Debugging
		System.out.println("Email: " + email);         // Debugging
		System.out.println("Password: " + password);   // Debugging
	    
		Utilisateur user = new Utilisateur(firstName, lastName, email, password);
		userDAO.register(user);
		  response.sendRedirect(request.getContextPath() + "/login");
	   
		
	}

}
