# Projet Gestion Club Vidéo - JavaFX & MySQL

Ce projet est une application de gestion de club vidéo simple, conçue pour un étudiant débutant en Java.

## 📁 Structure du projet

- `src/clubvideo/MainApp.java` : Point d'entrée de l'application.
- `src/clubvideo/model/` : Classes de données (Abonne, Cassette, Location).
- `src/clubvideo/dao/` : Classes d'accès aux données (JDBC).
- `src/clubvideo/controller/` : Logique de l'interface graphique.
- `src/clubvideo/view/` : Interfaces graphiques (FXML).
- `src/clubvideo/util/` : Utilitaire de connexion à la base de données.
- `sql/setup.sql` : Script pour créer la base de données MySQL.

## 🚀 Comment exécuter le projet avec Eclipse

### 1. Prérequis

- Installer **JDK 8** (ou supérieur, mais attention à la configuration JavaFX pour Java 11+).
- Installer **MySQL** (via XAMPP, WAMP ou MySQL Installer).
- Télécharger le connecteur JDBC MySQL (`mysql-connector-java-x.x.x.jar`).

### 2. Base de données

1. Ouvrez votre outil de gestion MySQL (ex: PHPMyAdmin).
2. Créez une base de données nommée `club_video`.
3. Importez le fichier `sql/setup.sql`.

### 3. Configuration dans Eclipse

1. Créez un nouveau **Java Project** dans Eclipse nommé `ClubVideo`.
2. Faites un clic droit sur le projet > **Properties** > **Java Build Path**.
3. Dans l'onglet **Libraries**, cliquez sur **Add External JARs...** et ajoutez le connecteur JDBC (`mysql-connector-java`).
4. Si vous utilisez Java 11 ou plus, vous devrez aussi ajouter les bibliothèques JavaFX dans le module-path et ajouter des arguments VM.
5. Copiez les dossiers du dossier `src` dans le dossier `src` de votre projet Eclipse.

### 4. Configuration de la connexion

Ouvrez le fichier `src/clubvideo/util/DatabaseConnection.java` et modifiez les constantes `USER` et `PASSWORD` si nécessaire (par défaut : `root` et vide).

### 5. Lancement

Allez sur `MainApp.java`, faites un clic droit > **Run As** > **Java Application**.

---

## 🔑 Identifiants de connexion par défaut

- **Utilisateur :** admin
- **Mot de passe :** admin123

## 💡 Points clés du code

- **JDBC** : Utilisation de `PreparedStatement` pour sécuriser les requêtes SQL.
- **FXML** : Séparation entre le design (XML) et la logique (Java).
- **Règle métier** : Dans `LocationDAO.java`, une vérification empêche d'ajouter une location si l'abonné possède déjà 3 cassettes non rendues.
