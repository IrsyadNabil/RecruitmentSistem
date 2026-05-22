package Dao;

import Model.AndroidDeveloper;
import Model.Candidate;
import Model.WebDeveloper;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * CandidateDAO — implementasi operasi CRUD ke database.
 * Menggunakan PreparedStatement untuk keamanan dari SQL Injection.
 */
public class CandidateDAO {

    // ===== CREATE =====
    public void addCandidate(Candidate c) throws Exception {
        String sql = "INSERT INTO recruit (nama, path, writing, coding, interview, score, status) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getPath());
            ps.setDouble(3, c.getWriting());
            ps.setDouble(4, c.getCoding());
            ps.setDouble(5, c.getInterview());
            ps.setDouble(6, c.calculateScore());  // dihitung otomatis dari model
            ps.setString(7, c.getStatus());       // ditentukan otomatis dari model
            ps.executeUpdate();
        }
    }

    // ===== UPDATE =====
    public void updateCandidate(Candidate c) throws Exception {
        String sql = "UPDATE recruit SET nama=?, path=?, writing=?, coding=?, interview=?, score=?, status=? "
                   + "WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, c.getName());
            ps.setString(2, c.getPath());
            ps.setDouble(3, c.getWriting());
            ps.setDouble(4, c.getCoding());
            ps.setDouble(5, c.getInterview());
            ps.setDouble(6, c.calculateScore());
            ps.setString(7, c.getStatus());
            ps.setInt(8, c.getId());
            ps.executeUpdate();
        }
    }

    // ===== DELETE =====
    public void deleteCandidate(int id) throws Exception {
        String sql = "DELETE FROM recruit WHERE id=?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }

    // ===== READ =====
    public List<Candidate> getAllCandidates() throws Exception {
        List<Candidate> list = new ArrayList<>();
        String sql = "SELECT * FROM recruit";

        try (Connection conn = DBConnection.getConnection();
             Statement st = conn.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {
                Candidate c;

                // Polymorphism: buat object sesuai path-nya
                if ("Android Dev".equals(rs.getString("path"))) {
                    c = new AndroidDeveloper(
                            rs.getString("nama"),
                            rs.getDouble("writing"),
                            rs.getDouble("coding"),
                            rs.getDouble("interview")
                    );
                } else {
                    c = new WebDeveloper(
                            rs.getString("nama"),
                            rs.getDouble("writing"),
                            rs.getDouble("coding"),
                            rs.getDouble("interview")
                    );
                }

                c.setId(rs.getInt("id"));
                list.add(c);
            }
        }

        return list;
    }
}
