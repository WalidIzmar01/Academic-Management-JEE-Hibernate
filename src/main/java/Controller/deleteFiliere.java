package Controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.filiereDAO;

/**
 * Servlet implementation class deleteFiliere
 */
@WebServlet("/admin/deleteFiliere")
public class deleteFiliere extends HttpServlet {
	private static final long serialVersionUID = 1L;
	filiereDAO filiereDAO;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public deleteFiliere() {
        super();
        // TODO Auto-generated constructor stub
        this.filiereDAO=new filiereDAO();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String idString = request.getParameter("id");
		
		try {
			int id = Integer.parseInt(idString);
			if(filiereDAO.deleteFiliere(id))
			{
				System.out.println("deleted");
				response.sendRedirect("departements");
			}
			else {
	            // Handle error (e.g., show an error message)
	            request.setAttribute("errorMessage", "Failed to update the filière. Please try again.");
	           
	            RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/admin/adminPanel.jsp");
	            dispatcher.forward(request, response);
	        }
			
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		doGet(request, response);
	}

}
