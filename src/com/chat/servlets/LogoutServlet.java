package com.chat.servlets;

import com.chat.dao.UserDAO;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

@WebServlet("/logout")
public class LogoutServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        if (session != null) {
            Integer userId = (Integer) session.getAttribute("userId");
            
            if (userId != null) {
                // Mettre à jour le statut à "offline"
                userDAO.updateUserStatus(userId, "offline");
            }
            
            session.invalidate();
        }
        
        response.sendRedirect("login");
    }
}
