/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

// Model thể loại sách (tương ứng một dòng trong bảng TheLoai)
public class TheLoai {
    private String maTL, tenTL;

    public TheLoai(String maTL, String tenTL) {
        this.maTL = maTL;
        this.tenTL = tenTL;
    }
    public String getMaTL() { return maTL; }
    public String getTenTL() { return tenTL; }
}
