/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */package dao;

import db.DBConnection;
import model.DocGia;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO thao tác với bảng DocGia
public class DocGiaDAO {

    // Lấy danh sách độc giả, tìm theo mã hoặc họ tên
    public List<DocGia> getAll(String tk) throws Exception {
        String sql = "SELECT * FROM DocGia WHERE MaDG LIKE ? OR HoTen LIKE ?";
        List<DocGia> ds = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setNString(1, "%" + tk + "%");
            ps.setNString(2, "%" + tk + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new DocGia(rs.getString("MaDG"), rs.getString("HoTen"),
                        rs.getDate("NgaySinh"), rs.getString("GioiTinh"),
                        rs.getString("DiaChi"), rs.getString("SDT"), rs.getString("Email")));
            }
        }
        return ds;
    }

    // Thêm độc giả mới
    public void them(DocGia d) throws Exception {
        String sql = "INSERT INTO DocGia VALUES (?,?,?,?,?,?,?)";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, d.getMaDG());
            ps.setNString(2, d.getHoTen());
            ps.setDate(3, d.getNgaySinh());
            ps.setNString(4, d.getGioiTinh());
            ps.setNString(5, d.getDiaChi());
            ps.setString(6, d.getSdt());
            ps.setString(7, d.getEmail());
            ps.executeUpdate();
        }
    }

    // Sửa thông tin độc giả (tìm theo mã độc giả)
    public void sua(DocGia d) throws Exception {
        String sql = "UPDATE DocGia SET HoTen=?, NgaySinh=?, GioiTinh=?, DiaChi=?, SDT=?, Email=? WHERE MaDG=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setNString(1, d.getHoTen());
            ps.setDate(2, d.getNgaySinh());
            ps.setNString(3, d.getGioiTinh());
            ps.setNString(4, d.getDiaChi());
            ps.setString(5, d.getSdt());
            ps.setString(6, d.getEmail());
            ps.setString(7, d.getMaDG());
            ps.executeUpdate();
        }
    }

    // Xóa độc giả (lỗi nếu độc giả này đã có phiếu mượn)
    public void xoa(String maDG) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM DocGia WHERE MaDG=?")) {
            ps.setString(1, maDG);
            ps.executeUpdate();
        }
    }
}