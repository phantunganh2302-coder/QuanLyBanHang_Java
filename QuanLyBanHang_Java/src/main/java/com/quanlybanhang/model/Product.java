package com.quanlybanhang.model;

public class Product {
    private String maSP, tenSP, danhMuc;
    private double donGia;
    private int soLuongTon;

    public Product(String maSP, String tenSP, double donGia, int soLuongTon, String danhMuc) {
        this.maSP=maSP; this.tenSP=tenSP; this.donGia=donGia; this.soLuongTon=soLuongTon; this.danhMuc=danhMuc;
    }
    public String getMaSP(){return maSP;} public String getTenSP(){return tenSP;}
    public double getDonGia(){return donGia;} public int getSoLuongTon(){return soLuongTon;}
    public String getDanhMuc(){return danhMuc;}
}
