/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ASUS
 */
public class NguoiDung {
    private String ma;
    private String ten;
    private String gioiTinh;
    private String soDienThoai;
    private String diaChi;
    private String email;

    public NguoiDung() {
    }

    public NguoiDung(String ma, String ten, String gioiTinh, String soDienThoai, String diaChi, String email) {
        this.ma = ma;
        this.ten = ten;
        this.gioiTinh = gioiTinh;
        this.soDienThoai = soDienThoai;
        this.diaChi = diaChi;
        this.email = email;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getTen() {
        return ten;
    }

    public void setTen(String ten) {
        this.ten = ten;
    }

    public String getGioiTinh() {
        return gioiTinh;
    }

    public void setGioiTinh(String gioiTinh) {
        this.gioiTinh = gioiTinh;
    }

    public String getSoDienThoai() {
        return soDienThoai;
    }

    public void setSoDienThoai(String soDienThoai) {
        this.soDienThoai = soDienThoai;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
    
    public void inThongTin(){
        System.out.println("------------------------");
        System.out.println("Mã người dùng: " + ma);
        System.out.println("Tên người dùng: " + ten);
        System.out.println("Giới tính: " + gioiTinh);
        System.out.println("Số điện thoại: " + soDienThoai);
        System.out.println("Địa chỉ: " + diaChi);
        System.out.println("Email: " + email);
        System.out.print("🏡 Các nhà trọ đang quản lý: ");
        if (danhSachNhaTro.isEmpty()) {
            System.out.println("Chưa có nhà trọ nào.");
        } else {
            System.out.println();
            for (NhaTro nt : danhSachNhaTro) {
                // In lùi vào 1 chút cho đẹp, hiển thị Mã và Loại hình nhà trọ
                System.out.println("   - Mã: " + nt.getMa() + " | Loại: " + nt.getLoaiHinh() + " | Trạng thái: " + nt.getTrangThai().getttphong());
            }
        }
    }
    private List<NhaTro> danhSachNhaTro = new ArrayList<>(); // Quan hệ 1-N

    // Thêm hàm để add nhà trọ cho người dùng này
    public void themNhaTroSohuu(NhaTro nt) {
        this.danhSachNhaTro.add(nt);
    }
}
