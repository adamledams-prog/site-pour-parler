package com.chat.servlets;

import com.chat.dao.MessageDAO;
import com.chat.models.Message;
import com.google.gson.Gson;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

@WebServlet("/message")
public class MessageServlet extends HttpServlet {
    private MessageDAO messageDAO = new MessageDAO();
    private Gson gson = new Gson();
    
    // Envoyer un message
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        
        int senderId = (int) session.getAttribute("userId");
        int receiverId = Integer.parseInt(request.getParameter("receiverId"));
        String messageText = request.getParameter("message");
        
        Message message = new Message(senderId, receiverId, messageText);
        
        boolean success = messageDAO.sendMessage(message);
        
        response.setContentType("application/json");
        PrintWriter out = response.getWriter();
        out.print("{\"success\": " + success + "}");
        out.flush();
    }
    
    // Récupérer les messages d'une conversation
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("userId") == null) {
            response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
            return;
        }
        
        int userId = (int) session.getAttribute("userId");
        int friendId = Integer.parseInt(request.getParameter("friendId"));
        
        List<Message> messages = messageDAO.getConversation(userId, friendId);
        
        // Marquer les messages comme lus
        messageDAO.markMessagesAsRead(friendId, userId);
        
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        PrintWriter out = response.getWriter();
        out.print(gson.toJson(messages));
        out.flush();
    }
}
