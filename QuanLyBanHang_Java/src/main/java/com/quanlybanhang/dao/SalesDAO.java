package com.quanlybanhang.dao;

import com.quanlybanhang.database.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class SalesDAO {
    public void checkout(String invoiceId, String customerId, Map<String,Integer> cart) throws SQLException {
        if(cart.isEmpty()) throw new SQLException("Chưa có sản phẩm trong hóa đơn.");
        try(Connection c=DatabaseConnection.getConnection()){
            c.setAutoCommit(false);
            try {
                double total=0;
                Map<String,Double> prices=new LinkedHashMap<>();
                for(var item:cart.entrySet()){
                    try(PreparedStatement p=c.prepareStatement("SELECT DonGia,SoLuongTon FROM SanPham WHERE MaSP=? FOR UPDATE")){
                        p.setString(1,item.getKey());
                        try(ResultSet r=p.executeQuery()){
                            if(!r.next())throw new SQLException("Không tìm thấy sản phẩm "+item.getKey());
                            if(r.getInt("SoLuongTon")<item.getValue())throw new SQLException("Không đủ tồn kho: "+item.getKey());
                            double price=r.getDouble("DonGia"); prices.put(item.getKey(),price); total+=price*item.getValue();
                        }
                    }
                }
                try(PreparedStatement p=c.prepareStatement("INSERT INTO HoaDon(MaHD,MaKH,TongTien) VALUES(?,?,?)")){
                    p.setString(1,invoiceId); if(customerId==null||customerId.isBlank())p.setNull(2,Types.VARCHAR);else p.setString(2,customerId);
                    p.setDouble(3,total);p.executeUpdate();
                }
                for(var item:cart.entrySet()){
                    try(PreparedStatement p=c.prepareStatement("INSERT INTO ChiTietHoaDon(MaHD,MaSP,SoLuong,DonGia) VALUES(?,?,?,?)")){
                        p.setString(1,invoiceId);p.setString(2,item.getKey());p.setInt(3,item.getValue());p.setDouble(4,prices.get(item.getKey()));p.executeUpdate();
                    }
                    try(PreparedStatement p=c.prepareStatement("UPDATE SanPham SET SoLuongTon=SoLuongTon-? WHERE MaSP=?")){
                        p.setInt(1,item.getValue());p.setString(2,item.getKey());p.executeUpdate();
                    }
                }
                if(customerId!=null&&!customerId.isBlank()){
                    try(PreparedStatement p=c.prepareStatement("UPDATE KhachHang SET DiemTichLuy=DiemTichLuy+? WHERE MaKH=?")){
                        p.setInt(1,(int)(total/100000));p.setString(2,customerId);p.executeUpdate();
                    }
                }
                c.commit();
            } catch(Exception ex){c.rollback(); if(ex instanceof SQLException)throw (SQLException)ex; throw new SQLException(ex);}
            finally{c.setAutoCommit(true);}
        }
    }
    public List<Object[]> invoices() throws SQLException {
        List<Object[]> rows=new ArrayList<>();
        String sql="SELECT h.MaHD,h.NgayLap,COALESCE(k.TenKH,'Khách lẻ') TenKH,h.TongTien FROM HoaDon h LEFT JOIN KhachHang k ON h.MaKH=k.MaKH ORDER BY h.NgayLap DESC";
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement(sql);ResultSet r=p.executeQuery()){
            while(r.next())rows.add(new Object[]{r.getString(1),r.getTimestamp(2),r.getString(3),r.getDouble(4)});
        }return rows;
    }
    public double revenue() throws SQLException {
        try(Connection c=DatabaseConnection.getConnection();PreparedStatement p=c.prepareStatement("SELECT COALESCE(SUM(TongTien),0) FROM HoaDon");ResultSet r=p.executeQuery()){r.next();return r.getDouble(1);}
    }
}
