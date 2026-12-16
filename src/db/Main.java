/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package db;

public class Main {
    public static void main(String[] args) {
        // try-with-resources: tự đóng kết nối khi chạy xong
        try (java.sql.Connection c = DBConnection.getConnection()) {
            System.out.println("Ket noi thanh cong!");   // kết nối được thì in dòng này
        } catch (Exception e) {
            e.printStackTrace();                         // lỗi thì in chi tiết ra cửa sổ Output
        }
    }
}
