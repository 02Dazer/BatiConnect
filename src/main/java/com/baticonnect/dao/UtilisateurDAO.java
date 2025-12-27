package com.baticonnect.dao;

import com.baticonnect.utils.DBConnection;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;
import java.util.List;
import java.util.ArrayList;

public class UtilisateurDAO {

    // Authentification de l'utilisateur (Email + Password + Role)
    public Map<String, String> authenticateUser(String email, String password, String role) {
        String sql = "SELECT * FROM utilisateurs WHERE email = ? AND mot_de_passe = ? AND role = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);
            stmt.setString(3, role);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapUser(rs);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // Authentification simplifiée (Email + Password uniquement)
    public Map<String, String> authenticateUser(String email, String password) {
        String sql = "SELECT * FROM utilisateurs WHERE email = ? AND mot_de_passe = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, email);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapUser(rs);

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean ajouterUtilisateur(String nom, String prenom, String email, String telephone, String password, String role, String adresse) {
        String sql = "INSERT INTO utilisateurs (nom, prenom, email, telephone, mot_de_passe, role, adresse) VALUES (?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nom);
            stmt.setString(2, prenom);
            stmt.setString(3, email);
            stmt.setString(4, telephone);
            stmt.setString(5, password);
            stmt.setString(6, role);
            stmt.setString(7, adresse);

            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean emailExiste(String email) {
        String sql = "SELECT COUNT(*) FROM utilisateurs WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return rs.getInt(1) > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public Map<String, String> getUserByEmail(String email) {
        String sql = "SELECT * FROM utilisateurs WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) return mapUser(rs);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean updateInfoPersonnelles(String email, String nom, String prenom, String telephone, String adresse) {
        String sql = "UPDATE utilisateurs SET nom = ?, prenom = ?, telephone = ?, adresse = ? WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, nom);
            stmt.setString(2, prenom);
            stmt.setString(3, telephone);
            stmt.setString(4, adresse);
            stmt.setString(5, email);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updatePhotoProfil(String email, String path) {
        String sql = "UPDATE utilisateurs SET photo_profil = ? WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, path);
            stmt.setString(2, email);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public void updateUserPreferences(String email, String langue, String theme) {
        String sql = "UPDATE utilisateurs SET langue = ?, theme = ? WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, langue);
            stmt.setString(2, theme);
            stmt.setString(3, email);
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public boolean updatePreferences(String email, String notifs) {
        String sql = "UPDATE utilisateurs SET notifications = ? WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, notifs);
            stmt.setString(2, email);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean supprimerUtilisateur(String email) {
        String sql = "DELETE FROM utilisateurs WHERE email = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, email);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    private Map<String, String> mapUser(ResultSet rs) throws SQLException {
        Map<String, String> user = new HashMap<>();
        user.put("id", String.valueOf(rs.getInt("id")));
        user.put("nom", rs.getString("nom"));
        user.put("prenom", rs.getString("prenom"));
        user.put("email", rs.getString("email"));
        user.put("telephone", rs.getString("telephone"));
        user.put("adresse", rs.getString("adresse"));
        user.put("role", rs.getString("role"));
        user.put("photo_profil", rs.getString("photo_profil"));
        user.put("langue", rs.getString("langue"));
        user.put("theme", rs.getString("theme"));
        user.put("notifications", rs.getString("notifications"));
        return user;
    }

    // ============================================================
    // MÉTHODES UTILITAIRES POUR LES CONTRÔLEURS
    // ============================================================

    public List<Map<String, String>> getAllUtilisateursByRole(String role) {
        List<Map<String, String>> list = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs WHERE role = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, role);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                list.add(mapUser(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public List<Map<String, String>> getAllUtilisateurs() {
        List<Map<String, String>> list = new ArrayList<>();
        String sql = "SELECT * FROM utilisateurs";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                list.add(mapUser(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public Map<String, String> getUtilisateurById(int id) {
        String sql = "SELECT * FROM utilisateurs WHERE id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                return mapUser(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}