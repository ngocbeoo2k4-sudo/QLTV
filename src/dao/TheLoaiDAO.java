/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author hngoc_2712
 */
package dao;

import db.DBConnection;
import model.TheLoai;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO thao tác với bảng TheLoai
public class TheLoaiDAO {

    // Lấy danh sách thể loại, lọc theo mã hoặc tên (từ khóa rỗng = lấy tất cả)
    public List<TheLoai> getAll(String tk) throws Exception {
        String sql = "SELECT MaTL, TenTL FROM TheLoai WHERE MaTL LIKE ? OR TenTL LIKE ?";
        List<TheLoai> ds = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setNString(1, "%" + tk + "%");
            ps.setNString(2, "%" + tk + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new TheLoai(rs.getString("MaTL"), rs.getString("TenTL")));
            }
        }
        return ds;
    }

    // Thêm thể loại mới
    public void them(TheLoai t) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("INSERT INTO TheLoai VALUES (?,?)")) {
            ps.setString(1, t.getMaTL());
            ps.setNString(2, t.getTenTL());
            ps.executeUpdate();
        }
    }

    // Sửa tên thể loại (tìm theo mã)
    public void sua(TheLoai t) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("UPDATE TheLoai SET TenTL=? WHERE MaTL=?")) {
            ps.setNString(1, t.getTenTL());
            ps.setString(2, t.getMaTL());
            ps.executeUpdate();
        }
    }

    // Xóa thể loại (lỗi nếu thể loại này vẫn còn sách)
    public void xoa(String maTL) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM TheLoai WHERE MaTL=?")) {
            ps.setString(1, maTL);
            ps.executeUpdate();
        }
    }
}
