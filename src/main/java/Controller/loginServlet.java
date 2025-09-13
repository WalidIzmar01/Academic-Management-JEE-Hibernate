package Controller;

import java.io.IOException;
import java.sql.SQLException;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import DAO.userDAO;
import model.Utilisateur;

@WebServlet("/login")
public class loginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;

    private userDAO userDAO;

    public loginServlet() {
        super();
        // Initialize DAO properly
        this.userDAO = new userDAO();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        RequestDispatcher dispatcher = request.getRequestDispatcher("WEB-INF/views/userLogin.jsp");
        dispatcher.forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String email = request.getParameter("email");
        String passwordString = request.getParameter("password");
        
        Utilisateur user = userDAO.login(email, passwordString);
		if (user != null) {
		    HttpSession session = request.getSession();
		    session.setAttribute("adminUser", user);
		    response.sendRedirect(request.getContextPath() + "/admin");
		    
		    
		    
		} else {
		    response.sendRedirect(request.getContextPath() + "/login");
		}
    }
}
