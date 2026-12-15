package com.quanlybanhang.model;

public class Customer {
    private String maKH, tenKH, soDienThoai, diaChi;
    private int diemTichLuy;
    public Customer(String maKH,String tenKH,String soDienThoai,String diaChi,int diemTichLuy){
        this.maKH=maKH;this.tenKH=tenKH;this.soDienThoai=soDienThoai;this.diaChi=diaChi;this.diemTichLuy=diemTichLuy;
    }
    public String getMaKH(){return maKH;} public String getTenKH(){return tenKH;}
    public String getSoDienThoai(){return soDienThoai;} public String getDiaChi(){return diaChi;}
    public int getDiemTichLuy(){return diemTichLuy;}
}
