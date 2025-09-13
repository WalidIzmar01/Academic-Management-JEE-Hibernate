package Controller;

import java.io.IOException;
import java.sql.SQLException;
import java.util.List;
import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import DAO.departementDAO;
import DAO.filiereDAO;
import model.filiere;

// Import your models and DAO


@WebServlet("/admin/filieres")
public class filieresServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    filiereDAO filiereDAO ;

    public filieresServlet() {
        super();
        this.filiereDAO=new filiereDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        // Retrieve departmentId from the request
        String departmentIdParam = request.getParameter("departmentId");
        System.out.println("laaaaaaast");
        
        if (departmentIdParam != null) {
            try {
                int departmentId = Integer.parseInt(departmentIdParam);
                
                // Fetch filieres for the department
                System.out.println(" + ???"+ departmentId);
                List<filiere> filieres = filiereDAO.getFilieresByDepartementId(departmentId);
                for (filiere filiere : filieres) {
                	System.out.println(filiere.getId());
					
				}
                if(filieres.isEmpty())
                {

                    request.setAttribute("errorMessage", "No filieres");
                    System.out.println("filieres empty");
                	  RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/admin/filieres.jsp");
                      dispatcher.forward(request, response);
                      return;
                	
                }
                // Set attributes for the request
                request.setAttribute("filieres", filieres);
                request.setAttribute("departmentId", departmentId);
                System.out.println(filieres.get(0).getNom()+" from filieres hhhhhhhh");
                System.out.println("haaaaaaaaaa");

                // Forward to JSP for display
                RequestDispatcher dispatcher = request.getRequestDispatcher("/WEB-INF/admin/filieres.jsp");
                dispatcher.forward(request, response);
              

            } catch (NumberFormatException e) {
                // Handle invalid departmentId format
                response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Invalid department ID");
            }
        } else {
            // Handle missing departmentId
            response.sendError(HttpServletResponse.SC_BAD_REQUEST, "Department ID is required");
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        doGet(request, response);
    }
}
