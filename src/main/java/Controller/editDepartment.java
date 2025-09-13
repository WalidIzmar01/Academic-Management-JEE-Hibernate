package Controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.departementDAO;
import model.departement;

/**
 * Servlet implementation class editDepartment
 */
@WebServlet("/admin/editDepartment")
public class editDepartment extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private departementDAO departementDAO ;
	departement departement = null;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public editDepartment() {
        super();
        // TODO Auto-generated constructor stub
        this.departementDAO=new departementDAO();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		String iddString = request.getParameter("id");
		
		try {
			int id = Integer.parseInt(iddString);
			
			this.departement= this.departementDAO.getDepartementById(id);
			
			request.setAttribute("department", departement);
			  RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/admin/editDepartment.jsp");
              dispatcher.forward(request, response);
		
		} catch (Exception e) {
			// TODO: handle exception
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String nomString = request.getParameter("nom");
		String deString = request.getParameter("description");
		departement departement = new departement(nomString,deString);
		
		if(this.departementDAO.updateDepartement(departement))
		{
			System.out.println("edited");
		    response.sendRedirect("departements");
			
		}
		else 
		{
			 // Handle error (e.g., show an error message)
		    request.setAttribute("errorMessage", "Failed to update the filière. Please try again.");
		    request.setAttribute("filiere", departement); // Keep the current data
		  
		    RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/admin/editDepartment.jsp");
		    dispatcher.forward(request, response);
		}
		
		
		
	}

}
