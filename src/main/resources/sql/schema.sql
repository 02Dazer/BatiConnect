-- ============================================================
-- 1. NETTOYAGE (Avec CASCADE pour PostgreSQL)
-- ============================================================
DROP TABLE IF EXISTS messages CASCADE;
DROP TABLE IF EXISTS rapports CASCADE;
DROP TABLE IF EXISTS ouvriers CASCADE;
DROP TABLE IF EXISTS materiel CASCADE;
DROP TABLE IF EXISTS projets CASCADE;
DROP TABLE IF EXISTS utilisateurs CASCADE;

-- ============================================================
-- 2. CRÉATION DES TABLES (Version PostgreSQL)
-- ============================================================

-- Table : UTILISATEURS
CREATE TABLE utilisateurs (
    id SERIAL PRIMARY KEY, -- 'SERIAL' remplace 'INT AUTO_INCREMENT'
    nom VARCHAR(50) NOT NULL,
    prenom VARCHAR(50) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telephone VARCHAR(20),
    mot_de_passe VARCHAR(255) NOT NULL,
    role VARCHAR(50) NOT NULL CHECK (role IN ('Gérant', 'Chef de Chantier', 'Client')),
    adresse VARCHAR(255),
    photo_profil VARCHAR(255) DEFAULT '/images/default-profile.png',
    langue VARCHAR(10) DEFAULT 'fr',
    theme VARCHAR(10) DEFAULT 'clair',
    notifications VARCHAR(10) DEFAULT '1111',
    date_creation TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Table : PROJETS
CREATE TABLE projets (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL UNIQUE,
    adresse VARCHAR(255),
    budget DECIMAL(15, 2),
    statut VARCHAR(50) DEFAULT 'En cours',
    client_id INT,
    chef_chantier_id INT,
    date_debut DATE,
    date_fin_prevue DATE,
    FOREIGN KEY (client_id) REFERENCES utilisateurs(id) ON DELETE SET NULL,
    FOREIGN KEY (chef_chantier_id) REFERENCES utilisateurs(id) ON DELETE SET NULL
);

-- Table : MATERIEL
CREATE TABLE materiel (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    type VARCHAR(50),
    quantite INT,
    unite VARCHAR(20),
    prix_unitaire DECIMAL(10, 2),
    fournisseur VARCHAR(100),
    date_achat DATE,
    projet_id INT,
    FOREIGN KEY (projet_id) REFERENCES projets(id) ON DELETE CASCADE
);

-- Table : OUVRIERS
CREATE TABLE ouvriers (
    id SERIAL PRIMARY KEY,
    nom VARCHAR(100) NOT NULL,
    cin VARCHAR(20),
    specialite VARCHAR(100),
    niveau VARCHAR(50),
    telephone VARCHAR(20),
    salaire DECIMAL(10, 2),
    projet VARCHAR(100),
    date_embauche DATE,
    statut VARCHAR(20) DEFAULT 'Actif'
);

-- Table : RAPPORTS
CREATE TABLE rapports (
    id SERIAL PRIMARY KEY,
    titre VARCHAR(150),
    type VARCHAR(50),
    contenu TEXT,
    statut VARCHAR(50) DEFAULT 'Brouillon',
    date_rapport DATE DEFAULT CURRENT_DATE,
    projet_id INT,
    auteur_id INT,
    FOREIGN KEY (projet_id) REFERENCES projets(id) ON DELETE CASCADE,
    FOREIGN KEY (auteur_id) REFERENCES utilisateurs(id) ON DELETE SET NULL
);

-- Table : MESSAGES
CREATE TABLE messages (
    id SERIAL PRIMARY KEY,
    expediteur_email VARCHAR(100),
    destinataire_email VARCHAR(100),
    contenu TEXT,
    projet VARCHAR(100),
    date_envoi TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

