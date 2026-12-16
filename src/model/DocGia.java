/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

// Model độc giả (tương ứng một dòng trong bảng DocGia)
public class DocGia {
    private String maDG, hoTen, gioiTinh, diaChi, sdt, email;
    private java.sql.Date ngaySinh;

    public DocGia(String maDG, String hoTen, java.sql.Date ngaySinh, String gioiTinh,
                  String diaChi, String sdt, String email) {
        this.maDG = maDG; this.hoTen = hoTen; this.ngaySinh = ngaySinh;
        this.gioiTinh = gioiTinh; this.diaChi = diaChi; this.sdt = sdt; this.email = email;
    }
    public String getMaDG() { return maDG; }
    public String getHoTen() { return hoTen; }
    public java.sql.Date getNgaySinh() { return ngaySinh; }
    public String getGioiTinh() { return gioiTinh; }
    public String getDiaChi() { return diaChi; }
    public String getSdt() { return sdt; }
    public String getEmail() { return email; }
}
