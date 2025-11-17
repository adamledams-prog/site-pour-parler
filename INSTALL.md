# Instructions d'installation

## Prérequis

1. **Java JDK 8+** installé
2. **Apache Tomcat 9+** installé
3. **MySQL** ou **PostgreSQL** installé
4. **Eclipse IDE** ou **IntelliJ IDEA** (recommandé)
5. **Connecteur JDBC MySQL** (`mysql-connector-java-8.0.x.jar`)
6. **Gson library** (`gson-2.10.1.jar`) pour JSON

## Étapes d'installation

### 1. Configuration de la base de données

```bash
# Se connecter à MySQL
mysql -u root -p

# Créer la base de données et importer le schéma
source database/schema.sql
```

### 2. Configuration du projet

1. Modifier les paramètres de connexion dans `src/com/chat/utils/DBConnection.java`:
   - Mettre à jour `USER` et `PASSWORD` selon votre configuration MySQL

### 3. Ajouter les bibliothèques

Télécharger et ajouter au classpath (`WebContent/WEB-INF/lib/`):
- [MySQL Connector/J](https://dev.mysql.com/downloads/connector/j/)
- [Gson](https://github.com/google/gson)

### 4. Déployer sur Tomcat

#### Option A - Avec Eclipse:
1. Clic droit sur le projet → Run As → Run on Server
2. Sélectionner Tomcat 9.0
3. Finish

#### Option B - Manuel:
1. Créer un fichier WAR: `jar -cvf chat-amis.war *`
2. Copier dans `TOMCAT_HOME/webapps/`
3. Démarrer Tomcat: `./bin/startup.sh` (Linux/Mac) ou `bin\startup.bat` (Windows)

### 5. Accéder à l'application

Ouvrir dans le navigateur:
```
http://localhost:8080/chat-amis/
```

## Comptes de test

Utilisez ces comptes pour tester l'application (déjà dans la base de données):

- **Utilisateur 1**: alice / password123
- **Utilisateur 2**: bob / password123
- **Utilisateur 3**: charlie / password123

## Structure du projet Eclipse

```
chat-amis/
├── src/
│   └── com/chat/
│       ├── models/
│       ├── dao/
│       ├── servlets/
│       └── utils/
├── WebContent/
│   ├── WEB-INF/
│   │   ├── lib/
│   │   └── web.xml
│   ├── pages/
│   ├── css/
│   └── js/
└── database/
```

## Dépannage

**Erreur de connexion à la base de données:**
- Vérifier que MySQL est démarré
- Vérifier les identifiants dans `DBConnection.java`
- Vérifier que le driver JDBC est dans `WEB-INF/lib/`

**Page blanche:**
- Vérifier les logs Tomcat dans `TOMCAT_HOME/logs/catalina.out`
- Vérifier que les JSP sont dans `WebContent/pages/`

**Erreur 404:**
- Vérifier que l'application est bien déployée
- Vérifier l'URL: `http://localhost:8080/chat-amis/`
