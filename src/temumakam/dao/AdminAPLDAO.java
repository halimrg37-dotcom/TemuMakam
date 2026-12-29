/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package temumakam.dao;

/**
 *
 * @author User
 */

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import temumakam.config.Database;
import temumakam.model.User;

public class AdminAPLDAO extends UserDAO {

    public List<User> semua() throws SQLException {
        List<User> daftar = new ArrayList<>();
        String sql = "SELECT id, nama, username FROM users ORDER BY id";
        try (Connection c = Database.getConnection();
             Statement st = c.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                daftar.add(buat(rs.getInt("id"), rs.getString("nama"), rs.getString("username")));
            }
        }
        return daftar;
    }

    public void hapus(int id) throws SQLException {
        try (Connection c = Database.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM users WHERE id = ?")) {
            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}
