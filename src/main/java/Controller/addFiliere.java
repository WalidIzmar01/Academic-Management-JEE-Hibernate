package Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.ArrayList;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.departementDAO;
import DAO.filiereDAO;
import model.departement;
import model.filiere;

/**
 * Servlet implementation class addFiliere
 */
@WebServlet("/admin/addFiliere")
public class addFiliere extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private departementDAO departementDAO;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public addFiliere() {
        super();
        // TODO Auto-generated constructor stub
        this.departementDAO=new departementDAO();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		ArrayList<departement> departements = null;
		departements=(ArrayList<departement>) this.departementDAO.getDepartments();			
			request.setAttribute("departements", departements);
			System.out.println("hhh");
			RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/admin/addFiliere.jsp");
			dispatcher.forward(request, response);

	        System.out.println("hhh2");
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		   String nom = request.getParameter("nom"); // Get filiere name
		    String nomChefFiliere = request.getParameter("nomChefFiliere"); // Get chef filiere name
		    int capacite = Integer.parseInt(request.getParameter("capacite")); // Get capacity
		    int idDepart = Integer.parseInt(request.getParameter("idDepart")); // Get selected department ID

		    // Optionally, print the data for debugging
		    System.out.println("Nom: " + nom);
		    System.out.println("Chef Filiere: " + nomChefFiliere);
		    System.out.println("Capacity: " + capacite);
		    System.out.println("Department ID: " + idDepart);

		    // Create a Filiere object (assuming you have a Filiere class)
		    filiere newFiliere = new filiere( nom, nomChefFiliere, capacite, departementDAO.getDepartementById(idDepart));

		    // Save the Filiere to the database (via DAO)
		    filiereDAO filiereDao = new filiereDAO();
		    try {
		        filiereDao.addFiliere(newFiliere);
		        System.out.println("filiere ajouter avec succes");
		        // Redirect or forward to a success page or list page
		        response.sendRedirect(request.getContextPath() + "/admin");
		    } catch (Exception e) {
		        e.printStackTrace();
		        // Handle errors (e.g., display an error message)
		        request.setAttribute("error", "Error adding filiere: " + e.getMessage());
		        request.getRequestDispatcher("/addFiliere.jsp").forward(request, response);
		    }
	}

}
