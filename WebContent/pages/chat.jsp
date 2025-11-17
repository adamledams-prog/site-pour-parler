<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.List" %>
<%@ page import="com.chat.models.User" %>
<%
    if (session == null || session.getAttribute("userId") == null) {
        response.sendRedirect("login");
        return;
    }
    
    User currentUser = (User) session.getAttribute("user");
    List<User> friends = (List<User>) request.getAttribute("friends");
%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Chat - Chat entre Amis</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.4.0/css/all.min.css">
    <link rel="stylesheet" href="css/style.css">
</head>
<body>
    <div class="container-fluid h-100">
        <div class="row h-100">
            <!-- Sidebar - Liste des amis -->
            <div class="col-md-3 bg-light border-end p-0">
                <div class="d-flex flex-column h-100">
                    <!-- Header -->
                    <div class="p-3 border-bottom bg-white">
                        <div class="d-flex justify-content-between align-items-center">
                            <h5 class="mb-0">💬 Chat Amis</h5>
                            <div class="dropdown">
                                <button class="btn btn-sm btn-link" type="button" data-bs-toggle="dropdown">
                                    <i class="fas fa-ellipsis-v"></i>
                                </button>
                                <ul class="dropdown-menu">
                                    <li><a class="dropdown-item" href="#"><i class="fas fa-user"></i> Profil</a></li>
                                    <li><a class="dropdown-item" href="#" data-bs-toggle="modal" data-bs-target="#searchModal"><i class="fas fa-user-plus"></i> Ajouter un ami</a></li>
                                    <li><hr class="dropdown-divider"></li>
                                    <li><a class="dropdown-item" href="logout"><i class="fas fa-sign-out-alt"></i> Déconnexion</a></li>
                                </ul>
                            </div>
                        </div>
                        <div class="text-muted small">
                            <i class="fas fa-circle text-success"></i> <%= currentUser.getFullName() %>
                        </div>
                    </div>
                    
                    <!-- Liste des amis -->
                    <div class="flex-grow-1 overflow-auto" id="friendsList">
                        <% if (friends != null && !friends.isEmpty()) { %>
                            <% for (User friend : friends) { %>
                                <div class="friend-item p-3 border-bottom" data-friend-id="<%= friend.getUserId() %>" onclick="selectFriend(<%= friend.getUserId() %>, '<%= friend.getFullName() %>')">
                                    <div class="d-flex align-items-center">
                                        <div class="avatar me-3">
                                            <img src="https://ui-avatars.com/api/?name=<%= friend.getFullName() %>&background=random" 
                                                 class="rounded-circle" width="50" height="50" alt="Avatar">
                                            <span class="status-indicator <%= friend.getStatus() %>"></span>
                                        </div>
                                        <div class="flex-grow-1">
                                            <h6 class="mb-0"><%= friend.getFullName() %></h6>
                                            <small class="text-muted">@<%= friend.getUsername() %></small>
                                        </div>
                                        <span class="badge bg-primary rounded-pill unread-count" style="display: none;">0</span>
                                    </div>
                                </div>
                            <% } %>
                        <% } else { %>
                            <div class="p-3 text-center text-muted">
                                <p>Pas encore d'amis</p>
                                <button class="btn btn-sm btn-primary" data-bs-toggle="modal" data-bs-target="#searchModal">
                                    <i class="fas fa-user-plus"></i> Ajouter des amis
                                </button>
                            </div>
                        <% } %>
                    </div>
                </div>
            </div>
            
            <!-- Zone de chat -->
            <div class="col-md-9 p-0 d-flex flex-column">
                <!-- Header du chat -->
                <div class="p-3 border-bottom bg-white" id="chatHeader" style="display: none;">
                    <div class="d-flex align-items-center">
                        <img id="chatAvatar" src="" class="rounded-circle me-3" width="40" height="40" alt="Avatar">
                        <div>
                            <h6 class="mb-0" id="chatName"></h6>
                            <small class="text-muted" id="chatStatus"></small>
                        </div>
                    </div>
                </div>
                
                <!-- Messages -->
                <div class="flex-grow-1 overflow-auto p-3 bg-light" id="messagesContainer">
                    <div class="text-center text-muted mt-5">
                        <i class="fas fa-comments fa-3x mb-3"></i>
                        <p>Sélectionnez un ami pour commencer à discuter</p>
                    </div>
                </div>
                
                <!-- Zone d'envoi de message -->
                <div class="p-3 border-top bg-white" id="messageInput" style="display: none;">
                    <form id="messageForm" onsubmit="sendMessage(event)">
                        <div class="input-group">
                            <input type="text" class="form-control" id="messageText" placeholder="Écrivez votre message..." required>
                            <button type="submit" class="btn btn-primary">
                                <i class="fas fa-paper-plane"></i> Envoyer
                            </button>
                        </div>
                    </form>
                </div>
            </div>
        </div>
    </div>
    
    <!-- Modal recherche d'amis -->
    <div class="modal fade" id="searchModal" tabindex="-1">
        <div class="modal-dialog">
            <div class="modal-content">
                <div class="modal-header">
                    <h5 class="modal-title">Rechercher des amis</h5>
                    <button type="button" class="btn-close" data-bs-dismiss="modal"></button>
                </div>
                <div class="modal-body">
                    <input type="text" class="form-control mb-3" id="searchInput" placeholder="Rechercher par nom...">
                    <div id="searchResults"></div>
                </div>
            </div>
        </div>
    </div>
    
    <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    <script src="js/chat.js"></script>
</body>
</html>
