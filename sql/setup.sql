-- Création de la base de données
CREATE DATABASE IF NOT EXISTS club_video;
USE club_video;

-- Table Abonne
CREATE TABLE IF NOT EXISTS abonne (
    id_abonne INT AUTO_INCREMENT PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    adresse VARCHAR(255),
    date_abonnement DATE NOT NULL,
    date_entree DATE NOT NULL
);

-- Table Cassette
CREATE TABLE IF NOT EXISTS cassette (
    id_cassette INT AUTO_INCREMENT PRIMARY KEY,
    titre VARCHAR(150) NOT NULL,
    auteur VARCHAR(100),
    duree INT, -- en minutes
    prix DECIMAL(10, 2),
    categorie VARCHAR(50)
);

-- Table Location
CREATE TABLE IF NOT EXISTS location (
    id_location INT AUTO_INCREMENT PRIMARY KEY,
    id_abonne INT,
    id_cassette INT,
    date_location DATE NOT NULL,
    date_retour DATE,
    FOREIGN KEY (id_abonne) REFERENCES abonne(id_abonne),
    FOREIGN KEY (id_cassette) REFERENCES cassette(id_cassette)
);

-- Table Utilisateur (pour la connexion)
CREATE TABLE IF NOT EXISTS utilisateur (
    id_util INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(50) NOT NULL UNIQUE,
    password VARCHAR(50) NOT NULL
);

-- Insertion d'un utilisateur par défaut
INSERT INTO utilisateur (username, password) VALUES ('admin', 'admin123');

-- Exemple de données
INSERT INTO cassette (titre, auteur, duree, prix, categorie) VALUES 
('Inception', 'Christopher Nolan', 148, 5.00, 'Sci-Fi'),
('The Matrix', 'Lana & Lilly Wachowski', 136, 4.00, 'Action'),
('Le Parrain', 'Francis Ford Coppola', 175, 4.50, 'Drame');

INSERT INTO abonne (nom, adresse, date_abonnement, date_entree) VALUES 
('Jean Dupont', '123 Rue de Paris', '2023-01-15', '2023-01-15'),
('Marie Curie', '45 Avenue des Sciences', '2022-11-20', '2022-12-01');
