/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ui;

import java.awt.*;
import javax.swing.*;

// Menu chính: màu sắc thống nhất với các form con (nền xanh lá nhạt, nút mặc định)
public class FrmMain extends JFrame {

    // Màu nền dùng chung với các form khác
    private static final Color MAU_NEN = new Color(232, 245, 233);

    public FrmMain() {
        setTitle("Quản lý thư viện");
        setDefaultCloseOperation(EXIT_ON_CLOSE);   // đóng menu chính thì thoát cả chương trình
        setSize(420, 440);
        setLocationRelativeTo(null);               // hiện giữa màn hình
        setResizable(false);
        getContentPane().setBackground(MAU_NEN);   // đổi màu nền của cửa sổ
        setLayout(new BorderLayout());

        // Tiêu đề: chữ đen đậm, nền trùng màu nền cửa sổ (giống tiêu đề các form con)
        JLabel lblTitle = new JLabel("QUẢN LÝ THƯ VIỆN", SwingConstants.CENTER);
        lblTitle.setFont(new Font(Font.DIALOG, Font.BOLD, 24));
        lblTitle.setBorder(BorderFactory.createEmptyBorder(30, 0, 0, 0));   // chừa khoảng trống phía trên
        add(lblTitle, BorderLayout.NORTH);

        // Khu vực chứa các nút: lưới 5 hàng 1 cột
        JPanel pnl = new JPanel(new GridLayout(5, 1, 0, 15));
        pnl.setBackground(MAU_NEN);                                         // panel cùng màu nền để không bị lệch màu
        pnl.setBorder(BorderFactory.createEmptyBorder(30, 80, 40, 80));     // lề: trên, trái, dưới, phải

        JButton btnSach = taoNut("Quản lý sách");
        JButton btnTheLoai = taoNut("Quản lý thể loại");
        JButton btnDocGia = taoNut("Quản lý độc giả");
        JButton btnMuonTra = taoNut("Quản lý mượn trả");
        JButton btnThoat = taoNut("Thoát");

        // Mỗi nút mở một form tương ứng
        btnSach.addActionListener(e -> new FrmSach().setVisible(true));
        btnTheLoai.addActionListener(e -> new FrmTheLoai().setVisible(true));
        btnDocGia.addActionListener(e -> new FrmDocGia().setVisible(true));
        btnMuonTra.addActionListener(e -> new FrmMuonTra().setVisible(true));
        // Nút Thoát: hỏi xác nhận trước khi đóng
        btnThoat.addActionListener(e -> {
            int ok = JOptionPane.showConfirmDialog(this, "Bạn muốn thoát chương trình?",
                    "Xác nhận", JOptionPane.YES_NO_OPTION);
            if (ok == JOptionPane.YES_OPTION) System.exit(0);
        });

        pnl.add(btnSach);
        pnl.add(btnTheLoai);
        pnl.add(btnDocGia);
        pnl.add(btnMuonTra);
        pnl.add(btnThoat);
        add(pnl, BorderLayout.CENTER);
    }

    // Tạo nút giữ kiểu mặc định như các form con, chỉ chỉnh cỡ chữ cho dễ bấm
    private JButton taoNut(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font(Font.DIALOG, Font.PLAIN, 16));
        b.setFocusPainted(false);                       // bỏ khung nét đứt khi bấm
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));    // con trỏ hình bàn tay
        return b;
    }

    // Điểm bắt đầu chạy chương trình
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new FrmMain().setVisible(true));
    }
}