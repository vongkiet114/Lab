/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

  import java.util.Scanner;
/**
 *
 * @author Nguyen Van ANH Tuan
 */


public class SanPhamTieuDung extends SanPham {

    private double giamGia;

    public SanPhamTieuDung() {
    }

    public SanPhamTieuDung(double giamGia) {
        this.giamGia = giamGia;
    }

    public SanPhamTieuDung(double giamGia, String maSP, String tenSP, double donGia, int soLuong) {
        super(maSP, tenSP, donGia, soLuong);
        this.giamGia = giamGia;
    }

    public double getGiamGia() {
        return giamGia;
    }

    public void setGiamGia(double giamGia) {
        this.giamGia = giamGia;
    }
    

    @Override
    public void input() {
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập giảm giá (%): ");
        giamGia = sc.nextDouble();
    }

    @Override
    public double thanhtien() {
        double tong = super.thanhtien();
        return tong - tong * giamGia / 100;
    }

    @Override
    public void output() {
        super.output();
        System.out.println("Giảm giá: " + giamGia + "%");
        System.out.println("Thành tiền sau giảm giá: " + thanhtien());
    }
} 