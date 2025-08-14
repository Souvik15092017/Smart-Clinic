package dao;

import util.DatabaseUtil;
import java.sql.*;

public class AdminDAO {

    public boolean validateAdmin(String username, String password) {
        String sql = "SELECT * FROM admin WHERE user_name = ? AND password = ?";

        try (Connection conn = DatabaseUtil.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, username);
            stmt.setString(2, password);

            ResultSet rs = stmt.executeQuery();
            return rs.next(); 

        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
}

