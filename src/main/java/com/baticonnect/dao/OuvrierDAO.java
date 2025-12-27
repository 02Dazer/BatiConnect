package com.baticonnect.dao;

import com.baticonnect.models.Ouvrier;
import com.baticonnect.utils.DBConnection;
import java.sql.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OuvrierDAO {

    public List<Ouvrier> getAllOuvriers() {
        List<Ouvrier> list = new ArrayList<>();
        String sql = "SELECT * FROM ouvriers";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Date sqlDate = rs.getDate("date_embauche");
                LocalDate dateEmbauche = (sqlDate != null) ? sqlDate.toLocalDate() : LocalDate.now();

                Ouvrier o = new Ouvrier(
                        rs.getInt("id"),
                        rs.getString("nom"),
                        rs.getString("cin"),
                        rs.getString("specialite"),
                        rs.getString("niveau"),
                        rs.getString("telephone"),
                        rs.getDouble("salaire"),
                        rs.getString("projet"),
                        dateEmbauche,
                        rs.getString("statut")
                );
                list.add(o);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public boolean ajouterOuvrier(Ouvrier o) {
        String sql = "INSERT INTO ouvriers (nom, cin, specialite, niveau, telephone, salaire, projet, date_embauche, statut) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, o.getNom());
            stmt.setString(2, o.getCin());
            stmt.setString(3, o.getSpecialite());
            stmt.setString(4, o.getNiveau());
            stmt.setString(5, o.getTelephone());
            stmt.setDouble(6, o.getSalaire());
            stmt.setString(7, o.getProjet());
            stmt.setDate(8, Date.valueOf(o.getDateEmbauche()));
            stmt.setString(9, o.getStatut());

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean supprimerOuvrier(int id) {
        String sql = "DELETE FROM ouvriers WHERE id = ?";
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