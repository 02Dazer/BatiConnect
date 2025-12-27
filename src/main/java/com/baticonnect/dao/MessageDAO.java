package com.baticonnect.dao;

import com.baticonnect.models.Message;
import com.baticonnect.utils.DBConnection;
import java.sql.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class MessageDAO {
    public boolean envoyerMessage(String expediteurEmail, String destEmail, String contenu, String projetNom) {
        String sql = "INSERT INTO messages (expediteur_id, destinataire_id, projet_id, contenu, date_envoi) " +
                "VALUES ((SELECT id FROM utilisateurs WHERE email=?), (SELECT id FROM utilisateurs WHERE email=?), (SELECT id FROM projets WHERE nom=? LIMIT 1), ?, CURRENT_TIMESTAMP)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, expediteurEmail);
            stmt.setString(2, destEmail);
            stmt.setString(3, projetNom);
            stmt.setString(4, contenu);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) { e.printStackTrace(); return false; }
    }

    public List<Message> getMessagesForUser(String userEmail) {
        List<Message> msgs = new ArrayList<>();
        String sql = "SELECT m.*, u.email as exp_email, p.nom as p_nom FROM messages m " +
                "JOIN utilisateurs u ON m.expediteur_id = u.id " +
                "LEFT JOIN projets p ON m.projet_id = p.id " +
                "WHERE m.destinataire_id = (SELECT id FROM utilisateurs WHERE email=?)";
        try (Connection conn = DBConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, userEmail);
            ResultSet rs = stmt.executeQuery();
            while(rs.next()) {
                Message m = new Message(rs.getString("exp_email"), userEmail, rs.getString("contenu"), rs.getString("p_nom"));
                m.setLu(rs.getBoolean("lu"));
                m.setDateEnvoi(rs.getTimestamp("date_envoi").toLocalDateTime());
                msgs.add(m);
            }
        } catch (SQLException e) { e.printStackTrace(); }
        return msgs;
    }
}