package com.quanlybanhang.dao;

import com.quanlybanhang.database.DatabaseConnection;
import com.quanlybanhang.model.Customer;
import java.sql.*;
import java.util.*;

public class CustomerDAO {
    public List<Customer> all() throws SQLException {
        List<Customer> a=new ArrayList<>();
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT * FROM KhachHang ORDER BY MaKH");ResultSet r=p.executeQuery()){
            while(r.next())a.add(new Customer(r.getString("MaKH"),r.getString("TenKH"),r.getString("SoDienThoai"),r.getString("DiaChi"),r.getInt("DiemTichLuy")));
        }return a;
    }
    public void save(Customer x) throws SQLException {
        String s="INSERT INTO KhachHang(MaKH,TenKH,SoDienThoai,DiaChi,DiemTichLuy) VALUES(?,?,?,?,?) ON DUPLICATE KEY UPDATE TenKH=VALUES(TenKH),SoDienThoai=VALUES(SoDienThoai),DiaChi=VALUES(DiaChi),DiemTichLuy=VALUES(DiemTichLuy)";
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(s)){
            p.setString(1,x.getMaKH());p.setString(2,x.getTenKH());p.setString(3,x.getSoDienThoai());p.setString(4,x.getDiaChi());p.setInt(5,x.getDiemTichLuy());p.executeUpdate();
        }
    }
    public void delete(String id)throws SQLException{try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("DELETE FROM KhachHang WHERE MaKH=?")){p.setString(1,id);p.executeUpdate();}}
}
