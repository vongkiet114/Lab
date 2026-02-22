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

public class SanPhamDienTu extends SanPham {

    private String baoHanh;

    public SanPhamDienTu() {
    }

    public SanPhamDienTu(String baoHanh) {
        this.baoHanh = baoHanh;
    }

    public SanPhamDienTu(String baoHanh, String maSP, String tenSP, double donGia, int soLuong) {
        super(maSP, tenSP, donGia, soLuong);
        this.baoHanh = baoHanh;
    }

    public String getBaoHanh() {
        return baoHanh;
    }

    public void setBaoHanh(String baoHanh) {
        this.baoHanh = baoHanh;
    }
    
    
    @Override
    public void input() {
        super.input();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập thời gian bảo hành: ");
        baoHanh = sc.nextLine();
    }

    @Override
    public void output() {
        super.output();
        System.out.println("Bảo hành: " + baoHanh);
        System.out.println("Thành tiền: " + thanhtien());
    }
}
