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
 * Servlet implementation class editDepartment
 */
@WebServlet("/admin/editFiliere")
public class editFiliere extends HttpServlet {
	private static final long serialVersionUID = 1L;
	filiereDAO filiereDAO ;
	departementDAO departementDAO;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public editFiliere() {
        super();
        // TODO Auto-generated constructor stub
        this.filiereDAO=new filiereDAO();
        this.departementDAO=new departementDAO();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String idD = request.getParameter("id");
		ArrayList<departement> departements=null;
		departements = (ArrayList<departement>) this.departementDAO.getDepartments();
		
		int id = Integer.parseInt(idD);
		filiere filiere = this.filiereDAO.getFiliereById(id);
		//System.out.println("from editF id si " + filiere.getId());
		
		  request.setAttribute("filiere", filiere);
		    request.setAttribute("departements", departements);
		
		if(filiere!=null)
		{
			  RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/admin/editFiliere.jsp");
		        dispatcher.forward(request, response);
		}
		
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve parameters from the form
        int id = Integer.parseInt(request.getParameter("id"));
        System.out.println("id from post "+id);
        String nom = request.getParameter("nom");
        String nomChefFiliere = request.getParameter("nomChefFiliere");
        int capacite = Integer.parseInt(request.getParameter("capacite"));
        int idDepart = Integer.parseInt(request.getParameter("idDepart"));
        System.out.println("capacite "+ capacite);

        // Create a Filiere object with updated values
        filiere filiere = new filiere(id,nomChefFiliere, nomChefFiliere, capacite, departementDAO.getDepartementById(idDepart));
    
        // Update the filiere in the database
        boolean isUpdated = false;
		isUpdated = filiereDAO.updateFiliere(filiere);

        if (isUpdated) {
            // Redirect to the filiere list page after successful update
            response.sendRedirect("departements");
        } else {
            // Handle error (e.g., show an error message)
            request.setAttribute("errorMessage", "Failed to update the filière. Please try again.");
            request.setAttribute("filiere", filiere); // Keep the current data
            request.setAttribute("departements", departementDAO.getDepartments());
            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/admin/editFiliere.jsp");
            dispatcher.forward(request, response);
        }
    }
}

