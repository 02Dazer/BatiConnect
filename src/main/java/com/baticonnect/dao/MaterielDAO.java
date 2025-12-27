package com.baticonnect.dao;

import com.baticonnect.models.Materiel; // REQUIRED IMPORT
import com.baticonnect.utils.DBConnection; // REQUIRED IMPORT
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class MaterielDAO {

    public boolean ajouterMateriel(Materiel m) {
        String sql = "INSERT INTO materiel (nom, type, quantite, unite, prix_unitaire, fournisseur, date_achat, projet_id) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?, (SELECT id FROM projets WHERE nom = ? LIMIT 1))";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, m.getNom());
            stmt.setString(2, m.getType());
            stmt.setInt(3, m.getQuantite());
            stmt.setString(4, m.getUnite());
            stmt.setDouble(5, m.getPrix());
            stmt.setString(6, m.getFournisseur());
            stmt.setDate(7, java.sql.Date.valueOf(m.getDate()));
            stmt.setString(8, m.getProjet());

            int affected = stmt.executeUpdate();
            if (affected > 0) {
                try (ResultSet rs = stmt.getGeneratedKeys()) {
                    if (rs.next()) m.setId(rs.getInt(1));
                }
                return true;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public List<Materiel> getAllMateriels() {
        List<Materiel> liste = new ArrayList<>();
        String sql = "SELECT m.*, p.nom as nom_projet FROM materiel m LEFT JOIN projets p ON m.projet_id = p.id";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                LocalDate date = rs.getDate("date_achat") != null ? rs.getDate("date_achat").toLocalDate() : LocalDate.now();

                Materiel m = new Materiel(
                        rs.getString("nom"),
                        rs.getString("type"),
                        rs.getInt("quantite"),
                        rs.getString("unite"),
                        rs.getDouble("prix_unitaire"),
                        rs.getString("nom_projet"),
                        rs.getString("fournisseur"),
                        date
                );
                m.setId(rs.getInt("id"));
                liste.add(m);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return liste;
    }

    public boolean supprimerMateriel(int id) {
        String sql = "DELETE FROM materiel WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, id);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}