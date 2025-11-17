package com.chat.servlets;

import com.chat.dao.UserDAO;
import com.chat.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        request.getRequestDispatcher("/pages/register.jsp").forward(request, response);
    }
    
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String username = request.getParameter("username");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String firstName = request.getParameter("firstName");
        String lastName = request.getParameter("lastName");
        
        User user = new User();
        user.setUsername(username);
        user.setEmail(email);
        user.setPassword(password); // En production, hasher le mot de passe !
        user.setFirstName(firstName);
        user.setLastName(lastName);
        
        if (userDAO.registerUser(user)) {
            request.setAttribute("success", "Inscription réussie ! Vous pouvez maintenant vous connecter.");
            request.getRequestDispatcher("/pages/login.jsp").forward(request, response);
        } else {
            request.setAttribute("error", "Erreur lors de l'inscription. Le nom d'utilisateur ou l'email existe peut-être déjà.");
            request.getRequestDispatcher("/pages/register.jsp").forward(request, response);
        }
    }
}
