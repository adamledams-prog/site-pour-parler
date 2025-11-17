let currentFriendId = null;
let messageRefreshInterval = null;

// Sélectionner un ami
function selectFriend(friendId, friendName) {
    currentFriendId = friendId;
    
    // Mettre à jour l'interface
    document.querySelectorAll('.friend-item').forEach(item => {
        item.classList.remove('active');
    });
    
    document.querySelector(`[data-friend-id="${friendId}"]`).classList.add('active');
    
    // Afficher le header et l'input
    const chatHeader = document.getElementById('chatHeader');
    const messageInput = document.getElementById('messageInput');
    const chatName = document.getElementById('chatName');
    const chatAvatar = document.getElementById('chatAvatar');
    
    chatHeader.style.display = 'block';
    messageInput.style.display = 'block';
    chatName.textContent = friendName;
    chatAvatar.src = `https://ui-avatars.com/api/?name=${encodeURIComponent(friendName)}&background=random`;
    
    // Charger les messages
    loadMessages();
    
    // Rafraîchir les messages toutes les 3 secondes
    if (messageRefreshInterval) {
        clearInterval(messageRefreshInterval);
    }
    messageRefreshInterval = setInterval(loadMessages, 3000);
}

// Charger les messages
function loadMessages() {
    if (!currentFriendId) return;
    
    fetch(`message?friendId=${currentFriendId}`)
        .then(response => response.json())
        .then(messages => {
            displayMessages(messages);
        })
        .catch(error => console.error('Erreur:', error));
}

// Afficher les messages
function displayMessages(messages) {
    const container = document.getElementById('messagesContainer');
    const currentUserId = parseInt('<%= session.getAttribute("userId") %>');
    
    container.innerHTML = '';
    
    messages.forEach(message => {
        const messageDiv = document.createElement('div');
        const isSent = message.senderId === currentUserId;
        
        messageDiv.className = `message ${isSent ? 'sent' : 'received'}`;
        messageDiv.innerHTML = `
            <div>
                <div class="message-bubble">
                    ${escapeHtml(message.messageText)}
                </div>
                <div class="message-time">
                    ${formatTime(message.sentAt)}
                </div>
            </div>
        `;
        
        container.appendChild(messageDiv);
    });
    
    // Scroll vers le bas
    container.scrollTop = container.scrollHeight;
}

// Envoyer un message
function sendMessage(event) {
    event.preventDefault();
    
    if (!currentFriendId) return;
    
    const messageText = document.getElementById('messageText').value.trim();
    
    if (!messageText) return;
    
    const formData = new FormData();
    formData.append('receiverId', currentFriendId);
    formData.append('message', messageText);
    
    fetch('message', {
        method: 'POST',
        body: formData
    })
    .then(response => response.json())
    .then(data => {
        if (data.success) {
            document.getElementById('messageText').value = '';
            loadMessages();
        }
    })
    .catch(error => console.error('Erreur:', error));
}

// Formater l'heure
function formatTime(timestamp) {
    const date = new Date(timestamp);
    const now = new Date();
    const diff = now - date;
    
    // Moins d'une minute
    if (diff < 60000) {
        return 'À l\'instant';
    }
    
    // Moins d'une heure
    if (diff < 3600000) {
        const minutes = Math.floor(diff / 60000);
        return `Il y a ${minutes} min`;
    }
    
    // Aujourd'hui
    if (date.toDateString() === now.toDateString()) {
        return date.toLocaleTimeString('fr-FR', { hour: '2-digit', minute: '2-digit' });
    }
    
    // Hier
    const yesterday = new Date(now);
    yesterday.setDate(yesterday.getDate() - 1);
    if (date.toDateString() === yesterday.toDateString()) {
        return 'Hier ' + date.toLocaleTimeString('fr-FR', { hour: '2-digit', minute: '2-digit' });
    }
    
    // Date complète
    return date.toLocaleDateString('fr-FR') + ' ' + date.toLocaleTimeString('fr-FR', { hour: '2-digit', minute: '2-digit' });
}

// Échapper le HTML
function escapeHtml(text) {
    const div = document.createElement('div');
    div.textContent = text;
    return div.innerHTML;
}

// Rechercher des amis
let searchTimeout = null;
document.getElementById('searchInput')?.addEventListener('input', function(e) {
    clearTimeout(searchTimeout);
    const searchTerm = e.target.value.trim();
    
    if (searchTerm.length < 2) {
        document.getElementById('searchResults').innerHTML = '';
        return;
    }
    
    searchTimeout = setTimeout(() => {
        // TODO: Implémenter la recherche d'utilisateurs
        document.getElementById('searchResults').innerHTML = '<p class="text-muted">Fonctionnalité en cours de développement...</p>';
    }, 500);
});

// Nettoyer l'intervalle quand on quitte la page
window.addEventListener('beforeunload', function() {
    if (messageRefreshInterval) {
        clearInterval(messageRefreshInterval);
    }
});
