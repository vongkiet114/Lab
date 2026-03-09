/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author ASUS
 */
public class NhaTro {
    private String ma;
    private String loaiHinh;
    private String dienTich;
    private String giaPhong;
    private String diaChi;
    private String moTa;
    private String nguoiDangTin;
    private String nguoiLienHe;
    private TrangThaiPhong trangThai = TrangThaiPhong.TRONG;

    public NhaTro() {
    }

    public NhaTro(String ma, String loaiHinh, String dienTich, String giaPhong, String diaChi, String moTa, String nguoiDangTin, String nguoiLienHe) {
        this.ma = ma;
        this.loaiHinh = loaiHinh;
        this.dienTich = dienTich;
        this.giaPhong = giaPhong;
        this.diaChi = diaChi;
        this.moTa = moTa;
        this.nguoiDangTin = nguoiDangTin;
        this.nguoiLienHe = nguoiLienHe;
    }

    public String getMa() {
        return ma;
    }

    public void setMa(String ma) {
        this.ma = ma;
    }

    public String getLoaiHinh() {
        return loaiHinh;
    }

    public void setLoaiHinh(String loaiHinh) {
        this.loaiHinh = loaiHinh;
    }

    public String getDienTich() {
        return dienTich;
    }

    public void setDienTich(String dienTich) {
        this.dienTich = dienTich;
    }

    public String getGiaPhong() {
        return giaPhong;
    }

    public void setGiaPhong(String giaPhong) {
        this.giaPhong = giaPhong;
    }

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public String getMoTa() {
        return moTa;
    }

    public void setMoTa(String moTa) {
        this.moTa = moTa;
    }

    public String getNguoiDangTin() {
        return nguoiDangTin;
    }

    public void setNguoiDangTin(String nguoiDangTin) {
        this.nguoiDangTin = nguoiDangTin;
    }

    public String getNguoiLienHe() {
        return nguoiLienHe;
    }

    public void setNguoiLienHe(String nguoiLienHe) {
        this.nguoiLienHe = nguoiLienHe;
    }
    
    public TrangThaiPhong getTrangThai() {
        return trangThai;
    }

    public void setTrangThai(TrangThaiPhong trangThai) {
        this.trangThai = trangThai;
    }
    
    public void inThongTin(){
        System.out.println("------------------------");
        System.out.println("Mã nhà trọ: " + ma);
        System.out.println("Loại hình nhà trọ: " + loaiHinh);
        System.out.println("Diện tích: " + dienTich);
        System.out.println("Giá phòng: " + giaPhong);
        System.out.println("Địa chỉ: " + diaChi);
        System.out.println("Mô tả phòng: " + moTa);
        System.out.println("Người đăng tin: " + nguoiDangTin);
        System.out.println("Người liên hệ: " + nguoiLienHe);
        System.out.println("Trạng thái: " + trangThai.getttphong());
    }
}

