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
 * Servlet implementation class addDepartmentServlet
 */
@WebServlet("/admin/addDepartment")
public class addDepartmentServlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
	private departementDAO departementDAO;
	private departement departement;
	private filiereDAO filiereDAO;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public addDepartmentServlet() {
        super();
        // TODO Auto-generated constructor stub
        this.departementDAO = new departementDAO();
        this.filiereDAO=new filiereDAO();
        
        
    }
   
	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		
		ArrayList<filiere> filieres  = (ArrayList<filiere>) this.filiereDAO.getFilieres();
		for (filiere filiere : filieres) {
			System.out.println(filiere.getId()+"ASDfas");
		}
		
		  request.setAttribute("filieres", filieres);
		  RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/admin/addDepartment.jsp");
	        dispatcher.forward(request, response);
		
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	
		String nomString = request.getParameter("nom");
		String descriptionString = request.getParameter("description");
		
		departement departement = new departement(nomString,descriptionString);
		
		
		try {
			
			boolean reslt = this.departementDAO.addDepartement(departement);
			if(reslt)
			{
				response.sendRedirect("departements");
			}
			else 
			{
				request.setAttribute("errorMessage", "Departements not added");
			}
		} catch (Exception e) {
			// TODO: handle exception
		}
		//ArrayList<filiere> filieres = new ArrayList<>();
	
		
		/*for(int i=0;i<selectedFilieres.length;i++)
		{
			int id = Integer.parseInt(selectedFilieres[i]);
			try {
				filieres.add(this.filiereDAO.filiereById(id));
			} catch (ClassNotFoundException | SQLException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		}
		*/
		
		


		
		
		
	}

}
