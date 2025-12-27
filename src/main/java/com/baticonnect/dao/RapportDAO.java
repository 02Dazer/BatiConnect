package com.baticonnect.dao;

import com.baticonnect.models.Rapport;
import com.baticonnect.utils.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RapportDAO {

    public boolean ajouterRapport(Rapport r) {
        // Attention : on suppose que l'auteur_id est 1 (Admin) par défaut pour simplifier
        String sql = "INSERT INTO rapports (titre, type, contenu, statut, date_rapport, projet_id, auteur_id) " +
                "VALUES (?, ?, ?, ?, CURRENT_DATE, (SELECT id FROM projets WHERE nom = ? LIMIT 1), 1)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, r.getTitre()); // Utilisation de getTitre()
            stmt.setString(2, r.getType());
            stmt.setString(3, "");
            stmt.setString(4, "Brouillon");
            stmt.setString(5, r.getProjet());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Rapport> getAllRapports() {
        List<Rapport> liste = new ArrayList<>();
        String sql = "SELECT r.*, p.nom as nom_projet FROM rapports r LEFT JOIN projets p ON r.projet_id = p.id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                // Mapping DB 'titre' -> Modèle 'titre'
                Rapport r = new Rapport(
                        rs.getString("titre"),
                        rs.getString("nom_projet"),
                        rs.getString("type")
                );
                r.setId(rs.getInt("id"));
                r.setStatut(rs.getString("statut"));
                liste.add(r);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return liste;
    }
}