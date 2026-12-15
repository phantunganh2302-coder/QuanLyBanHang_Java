package com.quanlybanhang.dao;

import com.quanlybanhang.database.DatabaseConnection;
import java.sql.*;

public class AuthDAO {
    public String login(String username, String password) throws SQLException {
        String sql="SELECT VaiTro FROM TaiKhoan WHERE TenDangNhap=? AND MatKhau=?";
        try(Connection c=DatabaseConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,username); p.setString(2,password);
            try(ResultSet r=p.executeQuery()){ return r.next()?r.getString("VaiTro"):null; }
        }
    }
}
