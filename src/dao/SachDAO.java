/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */




package dao;

import db.DBConnection;
import model.Sach;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO (Data Access Object): chứa các câu lệnh SQL thao tác với bảng Sach
public class SachDAO {

    // Lấy danh sách sách, lọc theo từ khóa (từ khóa rỗng thì lấy tất cả)
    public List<Sach> getAll(String tuKhoa) throws Exception {
        // Dấu ? là tham số, sẽ được gán giá trị bên dưới (an toàn hơn nối chuỗi)
        String sql = "SELECT * FROM Sach WHERE MaSach LIKE ? OR TenSach LIKE ? OR TacGia LIKE ?";
        List<Sach> ds = new ArrayList<>();   // danh sách kết quả
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            // %từ khóa% nghĩa là chứa từ khóa ở bất kỳ vị trí nào
            // setNString dùng cho cột NVARCHAR để không lỗi tiếng Việt
            ps.setNString(1, "%" + tuKhoa + "%");
            ps.setNString(2, "%" + tuKhoa + "%");
            ps.setNString(3, "%" + tuKhoa + "%");
            ResultSet rs = ps.executeQuery();      // chạy câu SELECT
            while (rs.next()) {                    // duyệt từng dòng kết quả
                // Đọc từng cột, tạo đối tượng Sach rồi thêm vào danh sách
                ds.add(new Sach(rs.getString("MaSach"), rs.getString("TenSach"),
                        rs.getString("TacGia"), rs.getString("NhaXB"),
                        rs.getInt("NamXB"), rs.getInt("SoLuong"), rs.getString("MaTL")));
            }
        }
        return ds;
    }

    // Thêm một cuốn sách mới vào CSDL
    public void them(Sach s) throws Exception {
        String sql = "INSERT INTO Sach VALUES (?,?,?,?,?,?,?)";   // 7 cột theo đúng thứ tự trong bảng
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, s.getMaSach());
            ps.setNString(2, s.getTenSach());
            ps.setNString(3, s.getTacGia());
            ps.setNString(4, s.getNhaXB());
            ps.setInt(5, s.getNamXB());
            ps.setInt(6, s.getSoLuong());
            ps.setString(7, s.getMaTL());
            ps.executeUpdate();   // chạy câu INSERT
        }
    }

    // Cập nhật thông tin sách (tìm theo mã sách, mã sách không được đổi)
    public void sua(Sach s) throws Exception {
        String sql = "UPDATE Sach SET TenSach=?, TacGia=?, NhaXB=?, NamXB=?, SoLuong=?, MaTL=? WHERE MaSach=?";
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setNString(1, s.getTenSach());
            ps.setNString(2, s.getTacGia());
            ps.setNString(3, s.getNhaXB());
            ps.setInt(4, s.getNamXB());
            ps.setInt(5, s.getSoLuong());
            ps.setString(6, s.getMaTL());
            ps.setString(7, s.getMaSach());   // điều kiện WHERE
            ps.executeUpdate();
        }
    }

    // Xóa sách theo mã (sẽ lỗi nếu sách đã có phiếu mượn, do ràng buộc khóa ngoại)
    public void xoa(String maSach) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement("DELETE FROM Sach WHERE MaSach=?")) {
            ps.setString(1, maSach);
            ps.executeUpdate();
        }
    }
}
