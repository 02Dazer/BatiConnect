-- ============================================================
-- 3. INSERTION DES DONNÉES DE TEST (@test.com)
-- ============================================================

-- 3.1 UTILISATEURS
INSERT INTO utilisateurs (nom, prenom, email, telephone, mot_de_passe, role, adresse) VALUES
('Alami', 'Youssef', 'admin@test.com', '0661111111', '123456', 'Gérant', 'Casablanca, Maarif'),
('Bennani', 'Fatima', 'chef1@test.com', '0662222222', '123456', 'Chef de Chantier', 'Rabat, Agdal'),
('Idrissi', 'Karim', 'chef2@test.com', '0663333333', '123456', 'Chef de Chantier', 'Tanger, Centre'),
('Tazi', 'Ahmed', 'client@test.com', '0664444444', '123456', 'Client', 'Marrakech, Palmeraie');

-- 3.2 PROJETS
INSERT INTO projets (nom, adresse, budget, statut, client_id, chef_chantier_id, date_debut, date_fin_prevue) VALUES
('Résidence Les Oliviers', 'Marrakech, Rte Ourika', 2500000.00, 'En cours', 4, 2, '2024-01-15', '2025-06-30'),
('Villa Moderne', 'Casablanca, California', 1200000.00, 'Terminé', 4, 3, '2023-05-10', '2024-02-20'),
('Complexe Bureaux Zenith', 'Rabat, Technopolis', 5000000.00, 'En retard', 4, 2, '2024-03-01', '2025-12-31');

-- 3.3 MATERIEL
INSERT INTO materiel (nom, type, quantite, unite, prix_unitaire, fournisseur, date_achat, projet_id) VALUES
('Ciment Holcim', 'Gros Œuvre', 500, 'Sacs', 70.00, 'BatiMat', '2024-01-25', (SELECT id FROM projets WHERE nom='Résidence Les Oliviers')),
('Grue Mobile', 'Engin', 1, 'Unité', 150000.00, 'LocaMat', '2024-03-10', (SELECT id FROM projets WHERE nom='Complexe Bureaux Zenith')),
('Câbles Électriques', 'Électricité', 1000, 'Mètres', 5.00, 'ElecPro', '2024-02-15', (SELECT id FROM projets WHERE nom='Résidence Les Oliviers')),
('Peinture Blanche', 'Finition', 50, 'Seaux', 300.00, 'ColorMa', '2023-12-01', (SELECT id FROM projets WHERE nom='Villa Moderne'));

-- 3.4 OUVRIERS
INSERT INTO ouvriers (nom, cin, specialite, niveau, telephone, salaire, projet, date_embauche, statut) VALUES
('Hassan El-Khattabi', 'AB123456', 'Maçonnerie', 'Expert', '0600112233', 3500.00, 'Résidence Les Oliviers', '2024-01-20', 'Actif'),
('Omar Zaki', 'CD987654', 'Électricité', 'Intermédiaire', '0600445566', 4000.00, 'Résidence Les Oliviers', '2024-02-10', 'Actif'),
('Said Moutawakkil', 'EF112233', 'Plomberie', 'Expert', '0600778899', 3800.00, 'Complexe Bureaux Zenith', '2024-03-05', 'Actif'),
('Rachid Amrani', 'GH445566', 'Peinture', 'Débutant', '0600990011', 2800.00, 'Villa Moderne', '2023-06-15', 'Congé');

-- 3.5 RAPPORTS
INSERT INTO rapports (titre, type, contenu, statut, date_rapport, projet_id, auteur_id) VALUES
('Avancement Fondations', 'Hebdomadaire', 'Les fondations sont terminées à 100%.', 'Validé', '2024-02-28', (SELECT id FROM projets WHERE nom='Résidence Les Oliviers'), 2),
('Incident Livraison Béton', 'Incident', 'Retard de 4h dû au fournisseur.', 'En attente', '2024-04-10', (SELECT id FROM projets WHERE nom='Complexe Bureaux Zenith'), 2),
('Finitions Peinture RDC', 'Avancement', 'Peinture validée par le client.', 'Validé', '2024-02-15', (SELECT id FROM projets WHERE nom='Villa Moderne'), 3);

-- 3.6 MESSAGES
INSERT INTO messages (expediteur_email, destinataire_email, contenu, projet) VALUES
('client@test.com', 'admin@test.com', 'Bonjour, quand est-ce que la piscine sera creusée ?', 'Résidence Les Oliviers'),
('chef1@test.com', 'admin@test.com', 'Besoin de validation pour le budget supplémentaire.', 'Complexe Bureaux Zenith');
