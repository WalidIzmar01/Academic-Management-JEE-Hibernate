package Controller;

import java.io.IOException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.departementDAO;

/**
 * Servlet implementation class deleteDepartment
 */
@WebServlet("/admin/deleteDepartment")
public class deleteDepartment extends HttpServlet {
	private static final long serialVersionUID = 1L;
	departementDAO departementDAO;
	
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public deleteDepartment() {
        super();
        // TODO Auto-generated constructor stub
        this.departementDAO=new departementDAO();
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
				
		String idString = request.getParameter("id");
		try {
			
			int id =  Integer.parseInt(idString);
			if(this.departementDAO.deleteDepartement(id))
			{
	           System.out.println("deleted deprt");
	          response.sendRedirect("departements");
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
