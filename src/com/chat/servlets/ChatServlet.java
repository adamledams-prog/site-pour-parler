package com.chat.servlets;

import com.chat.dao.UserDAO;
import com.chat.models.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.util.List;

@WebServlet("/chat")
public class ChatServlet extends HttpServlet {
    private UserDAO userDAO = new UserDAO();
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        
        if (session == null || session.getAttribute("userId") == null) {
            response.sendRedirect("login");
            return;
        }
        
        int userId = (int) session.getAttribute("userId");
        
        // Récupérer la liste des amis
        List<User> friends = userDAO.getFriends(userId);
        request.setAttribute("friends", friends);
        
        request.getRequestDispatcher("/pages/chat.jsp").forward(request, response);
    }
}
