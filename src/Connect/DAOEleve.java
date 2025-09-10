package Connect;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import Models.Eleve;

public class DAOEleve {
    private static Connection conn = ConxDB.getInstance();

    // ================= SAVE =================
    public static int save(Eleve e) {
        int s = 0;
        String sql = "INSERT INTO eleves (id, nom, prenom, date_naissance, niveau) VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, e.getId());
            pstmt.setString(2, e.getNom());
            pstmt.setString(3, e.getPrenom());
            pstmt.setDate(4, java.sql.Date.valueOf(e.getDate())); // conversion
            pstmt.setString(5, e.getNiveau());

            s = pstmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return s;
    }

    // ================= UPDATE =================
    public static int UPDATE(Eleve e) {
        int s = 0;
        String sql = "UPDATE eleves SET nom=?, prenom=?, date_naissance=?, niveau=? WHERE id=?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, e.getNom());
            pstmt.setString(2, e.getPrenom());
            pstmt.setDate(3, java.sql.Date.valueOf(e.getDate()));
            pstmt.setString(4, e.getNiveau());
            pstmt.setInt(5, e.getId());

            s = pstmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return s;
    }

    // ================= DELETE =================
    public static int DELETE(int id) {
        int s = 0;
        String sql = "DELETE FROM eleves WHERE id=?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            s = pstmt.executeUpdate();
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return s;
    }

    // ================= FIND =================
    public static Eleve FIND(int id) {
        Eleve e = null;
        String sql = "SELECT * FROM eleves WHERE id=?";

        try (PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    e = new Eleve();
                    e.setId(rs.getInt("id"));
                    e.setNom(rs.getString("nom"));
                    e.setPrenom(rs.getString("prenom"));
                    e.setDate(rs.getDate("date_naissance").toString()); // conversion en String yyyy-MM-dd
                    e.setNiveau(rs.getString("niveau"));
                }
            }
        } catch (SQLException ex) {
            ex.printStackTrace();
        }
        return e;
    }
}
