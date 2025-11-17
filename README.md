# Chat entre Amis - Application JSP

Application de messagerie instantanée pour discuter entre amis.

## Fonctionnalités

- 👤 Inscription et connexion utilisateur
- 👥 Gestion de liste d'amis
- 💬 Chat en temps réel
- 📝 Historique des conversations
- 🔔 Notifications de nouveaux messages
- 🎨 Interface moderne et responsive

## Technologies

- JSP (JavaServer Pages)
- Servlet Java
- MySQL/PostgreSQL
- JDBC
- Bootstrap 5
- JavaScript/AJAX

## Structure du projet

```
jsp/
├── src/
│   └── com/
│       └── chat/
│           ├── models/
│           ├── dao/
│           ├── servlets/
│           └── utils/
├── WebContent/
│   ├── WEB-INF/
│   ├── css/
│   ├── js/
│   └── pages/
└── database/
    └── schema.sql
```

## Installation

1. Créer la base de données avec `schema.sql`
2. Configurer les paramètres de connexion dans `DBConnection.java`
3. Déployer sur Tomcat
4. Accéder à `http://localhost:8080/chat-amis/`
