package com.baticonnect.dao;

import com.baticonnect.models.Projet;
import com.baticonnect.utils.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ProjetDAO {

    public boolean ajouterProjet(Projet projet, int clientId, int chefId) {
        String sql = "INSERT INTO projets (nom, adresse, budget, statut, client_id, chef_chantier_id, date_debut, date_fin_prevue) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, projet.getNom());
            stmt.setString(2, projet.getAdresse());
            stmt.setDouble(3, projet.getBudget());
            stmt.setString(4, projet.getStatut());
            if(clientId > 0) stmt.setInt(5, clientId); else stmt.setNull(5, Types.INTEGER);
            if(chefId > 0) stmt.setInt(6, chefId); else stmt.setNull(6, Types.INTEGER);
            stmt.setDate(7, Date.valueOf(projet.getDateDebut()));
            stmt.setDate(8, Date.valueOf(projet.getDateFin()));
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Projet> getAllProjets() {
        List<Projet> projets = new ArrayList<>();
        String sql = "SELECT p.*, c.nom as c_nom, c.prenom as c_prenom, chef.nom as ch_nom, chef.prenom as ch_prenom " +
                "FROM projets p " +
                "LEFT JOIN utilisateurs c ON p.client_id = c.id " +
                "LEFT JOIN utilisateurs chef ON p.chef_chantier_id = chef.id";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                String client = (rs.getString("c_nom") != null) ? rs.getString("c_nom") + " " + rs.getString("c_prenom") : "N/A";
                String chef = (rs.getString("ch_nom") != null) ? rs.getString("ch_nom") + " " + rs.getString("ch_prenom") : "N/A";
                LocalDate debut = rs.getDate("date_debut") != null ? rs.getDate("date_debut").toLocalDate() : LocalDate.now();
                LocalDate fin = rs.getDate("date_fin_prevue") != null ? rs.getDate("date_fin_prevue").toLocalDate() : LocalDate.now();

                projets.add(new Projet(rs.getString("nom"), client, rs.getString("adresse"), rs.getDouble("budget"), rs.getString("statut"), chef, debut, fin));
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return projets;
    }
}