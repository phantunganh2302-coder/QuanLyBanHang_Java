package com.quanlybanhang.dao;

import com.quanlybanhang.database.DatabaseConnection;
import com.quanlybanhang.model.Product;
import java.sql.*;
import java.util.*;

public class ProductDAO {
    public List<Product> all() throws SQLException {
        List<Product> list=new ArrayList<>();
        try(Connection c=DatabaseConnection.getConnection(); PreparedStatement p=c.prepareStatement("SELECT * FROM SanPham ORDER BY MaSP"); ResultSet r=p.executeQuery()){
            while(r.next()) list.add(new Product(r.getString("MaSP"),r.getString("TenSP"),r.getDouble("DonGia"),r.getInt("SoLuongTon"),r.getString("DanhMuc")));
        } return list;
    }
    public void save(Product x) throws SQLException {
        String sql="INSERT INTO SanPham(MaSP,TenSP,DonGia,SoLuongTon,DanhMuc) VALUES(?,?,?,?,?) ON DUPLICATE KEY UPDATE TenSP=VALUES(TenSP),DonGia=VALUES(DonGia),SoLuongTon=VALUES(SoLuongTon),DanhMuc=VALUES(DanhMuc)";
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(sql)){
            p.setString(1,x.getMaSP());p.setString(2,x.getTenSP());p.setDouble(3,x.getDonGia());p.setInt(4,x.getSoLuongTon());p.setString(5,x.getDanhMuc());p.executeUpdate();
        }
    }
    public void delete(String id) throws SQLException {
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM SanPham WHERE MaSP=?")){
            p.setString(1,id);p.executeUpdate();
        }
    }
}
