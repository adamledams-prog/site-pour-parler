package com.chat.dao;

import com.chat.models.Message;
import com.chat.utils.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {
    
    // Envoyer un message
    public boolean sendMessage(Message message) {
        String sql = "INSERT INTO messages (sender_id, receiver_id, message_text) VALUES (?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, message.getSenderId());
            stmt.setInt(2, message.getReceiverId());
            stmt.setString(3, message.getMessageText());
            
            return stmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Récupérer la conversation entre deux utilisateurs
    public List<Message> getConversation(int userId1, int userId2) {
        List<Message> messages = new ArrayList<>();
        String sql = "SELECT m.*, u.username as sender_username, " +
                    "CONCAT(u.first_name, ' ', u.last_name) as sender_full_name " +
                    "FROM messages m " +
                    "INNER JOIN users u ON m.sender_id = u.user_id " +
                    "WHERE (m.sender_id = ? AND m.receiver_id = ?) " +
                    "OR (m.sender_id = ? AND m.receiver_id = ?) " +
                    "ORDER BY m.sent_at ASC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId1);
            stmt.setInt(2, userId2);
            stmt.setInt(3, userId2);
            stmt.setInt(4, userId1);
            
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                messages.add(extractMessageFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return messages;
    }
    
    // Récupérer les derniers messages non lus
    public List<Message> getUnreadMessages(int userId) {
        List<Message> messages = new ArrayList<>();
        String sql = "SELECT m.*, u.username as sender_username, " +
                    "CONCAT(u.first_name, ' ', u.last_name) as sender_full_name " +
                    "FROM messages m " +
                    "INNER JOIN users u ON m.sender_id = u.user_id " +
                    "WHERE m.receiver_id = ? AND m.is_read = FALSE " +
                    "ORDER BY m.sent_at DESC";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, userId);
            ResultSet rs = stmt.executeQuery();
            
            while (rs.next()) {
                messages.add(extractMessageFromResultSet(rs));
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return messages;
    }
    
    // Marquer les messages comme lus
    public boolean markMessagesAsRead(int senderId, int receiverId) {
        String sql = "UPDATE messages SET is_read = TRUE " +
                    "WHERE sender_id = ? AND receiver_id = ? AND is_read = FALSE";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, senderId);
            stmt.setInt(2, receiverId);
            
            stmt.executeUpdate();
            return true;
            
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // Compter les messages non lus d'un expéditeur
    public int getUnreadCount(int senderId, int receiverId) {
        String sql = "SELECT COUNT(*) as count FROM messages " +
                    "WHERE sender_id = ? AND receiver_id = ? AND is_read = FALSE";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setInt(1, senderId);
            stmt.setInt(2, receiverId);
            
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                return rs.getInt("count");
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        
        return 0;
    }
    
    // Méthode utilitaire pour extraire un Message du ResultSet
    private Message extractMessageFromResultSet(ResultSet rs) throws SQLException {
        Message message = new Message();
        message.setMessageId(rs.getInt("message_id"));
        message.setSenderId(rs.getInt("sender_id"));
        message.setReceiverId(rs.getInt("receiver_id"));
        message.setMessageText(rs.getString("message_text"));
        message.setRead(rs.getBoolean("is_read"));
        message.setSentAt(rs.getTimestamp("sent_at"));
        message.setSenderUsername(rs.getString("sender_username"));
        message.setSenderFullName(rs.getString("sender_full_name"));
        return message;
    }
}
