/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dao;

import db.DBConnection;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

// DAO xử lý mượn, trả sách (bảng MuonTra, có cập nhật số lượng trong bảng Sach)
public class MuonTraDAO {

    // Lấy danh sách phiếu mượn, nối 3 bảng để hiển thị họ tên độc giả và tên sách
    // tk: tìm theo mã độc giả, họ tên hoặc tên sách (rỗng = lấy tất cả)
    public List<Object[]> getAll(String tk) throws Exception {
        // CASE WHEN: tính trạng thái ngay trong câu SQL
        //   đã có ngày trả -> "Đã trả"; chưa trả mà quá hạn -> "Quá hạn"; còn lại -> "Đang mượn"
        String sql = "SELECT m.MaMuon, m.MaDG, d.HoTen, m.MaSach, s.TenSach, "
                   + "m.NgayMuon, m.HanTra, m.NgayTra, "
                   + "CASE WHEN m.NgayTra IS NOT NULL THEN N'Đã trả' "
                   + "     WHEN m.HanTra < CAST(GETDATE() AS DATE) THEN N'Quá hạn' "
                   + "     ELSE N'Đang mượn' END AS TrangThai "
                   + "FROM MuonTra m JOIN DocGia d ON m.MaDG = d.MaDG "
                   + "JOIN Sach s ON m.MaSach = s.MaSach "
                   + "WHERE m.MaDG LIKE ? OR d.HoTen LIKE ? OR s.TenSach LIKE ? "
                   + "ORDER BY m.MaMuon DESC";   // phiếu mới nhất lên đầu
        List<Object[]> ds = new ArrayList<>();
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setNString(1, "%" + tk + "%");
            ps.setNString(2, "%" + tk + "%");
            ps.setNString(3, "%" + tk + "%");
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                ds.add(new Object[]{rs.getInt(1), rs.getString(2), rs.getString(3),
                    rs.getString(4), rs.getString(5), rs.getDate(6),
                    rs.getDate(7), rs.getDate(8), rs.getString(9)});
            }
        }
        return ds;
    }

    // Lập phiếu mượn: trừ 1 cuốn trong kho rồi ghi phiếu mượn
    public void muon(String maDG, String maSach, java.sql.Date ngayMuon, java.sql.Date hanTra) throws Exception {
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);   // tắt tự lưu: gom nhiều lệnh thành một giao dịch
            try {
                // Bước 1: trừ số lượng, chỉ trừ được khi còn sách (SoLuong > 0)
                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE Sach SET SoLuong = SoLuong - 1 WHERE MaSach=? AND SoLuong > 0")) {
                    ps.setString(1, maSach);
                    if (ps.executeUpdate() == 0) {   // 0 dòng bị ảnh hưởng nghĩa là hết sách
                        throw new Exception("Sách này đã hết, không thể mượn");
                    }
                }
                // Bước 2: ghi phiếu mượn (MaMuon tự tăng, NgayTra để trống)
                try (PreparedStatement ps = c.prepareStatement(
                        "INSERT INTO MuonTra (MaDG, MaSach, NgayMuon, HanTra) VALUES (?,?,?,?)")) {
                    ps.setString(1, maDG);
                    ps.setString(2, maSach);
                    ps.setDate(3, ngayMuon);
                    ps.setDate(4, hanTra);
                    ps.executeUpdate();
                }
                c.commit();       // cả 2 bước thành công thì lưu thật
            } catch (Exception e) {
                c.rollback();     // có lỗi thì hủy cả 2 bước, số lượng sách giữ nguyên
                throw e;
            }
        }
    }

    // Trả sách: ghi ngày trả là hôm nay rồi cộng lại 1 cuốn vào kho
    public void tra(int maMuon) throws Exception {
        try (Connection c = DBConnection.getConnection()) {
            c.setAutoCommit(false);
            try {
                // Bước 1: ghi ngày trả, chỉ áp dụng cho phiếu chưa trả (NgayTra IS NULL)
                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE MuonTra SET NgayTra = CAST(GETDATE() AS DATE) WHERE MaMuon=? AND NgayTra IS NULL")) {
                    ps.setInt(1, maMuon);
                    if (ps.executeUpdate() == 0) {
                        throw new Exception("Phiếu này đã được trả rồi hoặc không tồn tại");
                    }
                }
                // Bước 2: cộng lại số lượng cho đúng cuốn sách của phiếu đó
                try (PreparedStatement ps = c.prepareStatement(
                        "UPDATE Sach SET SoLuong = SoLuong + 1 "
                        + "WHERE MaSach = (SELECT MaSach FROM MuonTra WHERE MaMuon=?)")) {
                    ps.setInt(1, maMuon);
                    ps.executeUpdate();
                }
                c.commit();
            } catch (Exception e) {
                c.rollback();
                throw e;
            }
        }
    }

    // Xóa phiếu mượn, chỉ cho xóa phiếu đã trả (tránh làm sai số lượng sách trong kho)
    public void xoa(int maMuon) throws Exception {
        try (Connection c = DBConnection.getConnection();
             PreparedStatement ps = c.prepareStatement(
                 "DELETE FROM MuonTra WHERE MaMuon=? AND NgayTra IS NOT NULL")) {
            ps.setInt(1, maMuon);
            if (ps.executeUpdate() == 0) {
                throw new Exception("Chỉ xóa được phiếu đã trả sách");
            }
        }
    }
}
