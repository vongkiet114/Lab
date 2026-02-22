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
public class SanPham {

    protected String maSP;
    protected String tenSP;
    protected double donGia;
    protected int soLuong;

    public SanPham() {
    }

    public SanPham(String maSP, String tenSP, double donGia, int soLuong) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public double getDonGia() {
        return donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }
    Scanner sc = new Scanner(System.in);
//Y5 

    public void input() {
        while (true) {
            System.out.print("Nhập mã SP (SPXXX): ");
            maSP = sc.nextLine();
            if (maSP.matches("SP\\d{3}")) {
                break;
            }
            System.out.println("Sai định dạng!");
        }
        System.out.println("Nhap ten san pham: ");
        tenSP = sc.nextLine();
        System.out.println("Nhap don gia: ");
        donGia = sc.nextDouble();
        System.out.println("Nhap so luong: ");
        soLuong = sc.nextInt();
    }
//Y2

    public void output() {
        System.out.println("------------------------");
        System.out.println("Mã sản phẩm: " + maSP);
        System.out.println("Tên sản phẩm: " + tenSP);
        System.out.println("Đơn giá: " + donGia);
        System.out.println("Số lượng: " + soLuong);
        System.out.println("Thành tiền: " + thanhtien());
    }
//Y3

    public double thanhtien() {
        return donGia * soLuong;
    }

    public void capNhat() {
        sc.nextLine(); 
        System.out.print("Tên mới: ");
        tenSP = sc.nextLine();

        System.out.print("Đơn giá mới: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Số lượng mới: ");
        soLuong = Integer.parseInt(sc.nextLine());
    }

}
