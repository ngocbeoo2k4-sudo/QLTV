/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

import java.io.FileInputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBConnection {

    // Hàm tạo kết nối đến SQL Server, các DAO sẽ gọi hàm này mỗi khi cần truy vấn
    public static Connection getConnection() throws Exception {
        // Properties dùng để đọc file cấu hình dạng key=value
        Properties p = new Properties();
        // Đọc file config.properties nằm cùng thư mục chạy chương trình
        try (FileInputStream in = new FileInputStream("config.properties")) {
            p.load(in);
        }
        // Ghép chuỗi kết nối: máy chủ, cổng, tên database
        // trustServerCertificate=true để tránh lỗi chứng chỉ SSL khi chạy trên máy cá nhân
        String url = "jdbc:sqlserver://" + p.getProperty("server") + ":" + p.getProperty("port")
                + ";databaseName=" + p.getProperty("database")
                + ";encrypt=true;trustServerCertificate=true";
        // Đăng nhập bằng tài khoản và mật khẩu trong file cấu hình
        return DriverManager.getConnection(url, p.getProperty("user"), p.getProperty("password"));
    }
}
