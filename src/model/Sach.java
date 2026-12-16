/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


package model;

// Lớp model: chứa dữ liệu của một cuốn sách (tương ứng một dòng trong bảng Sach)
public class Sach {
    // Các thuộc tính, tên giống cột trong CSDL
    private String maSach, tenSach, tacGia, nhaXB, maTL;
    private int namXB, soLuong;

    // Hàm tạo: truyền đủ dữ liệu để tạo một đối tượng Sach
    public Sach(String maSach, String tenSach, String tacGia, String nhaXB,
                int namXB, int soLuong, String maTL) {
        this.maSach = maSach; this.tenSach = tenSach; this.tacGia = tacGia;
        this.nhaXB = nhaXB; this.namXB = namXB; this.soLuong = soLuong; this.maTL = maTL;
    }

    // Các hàm get: để lớp khác (DAO, form) đọc dữ liệu ra
    public String getMaSach() { return maSach; }
    public String getTenSach() { return tenSach; }
    public String getTacGia() { return tacGia; }
    public String getNhaXB() { return nhaXB; }
    public int getNamXB() { return namXB; }
    public int getSoLuong() { return soLuong; }
    public String getMaTL() { return maTL; }
}