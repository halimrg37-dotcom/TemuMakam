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
import temumakam.config.Database;
import temumakam.model.AdminAPL;
import temumakam.model.AdminTPU;
import temumakam.model.User;

public abstract class UserDAO {
public User login(String username, char[] password) throws SQLException {
    String sql = "SELECT id, nama, password FROM users WHERE username = ?";
    try (Connection c = Database.getConnection();
         PreparedStatement ps = c.prepareStatement(sql)) {
        ps.setString(1, username);
        try (ResultSet rs = ps.executeQuery()) {
            if (rs.next() && rs.getString("password").equals(new String(password))) {
                return buat(rs.getInt("id"), rs.getString("nama"), username);
            }
            return null;
        }
    }
}

protected User buat(int id, String nama, String username) {
    if (username.equals("admin")) return new AdminAPL(id, nama, username);
    if (username.startsWith("tpu_")) return new AdminTPU(id, nama, username);
    return new User(id, nama, username);
}
}