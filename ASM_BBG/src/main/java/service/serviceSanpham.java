/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package service;

import java.util.ArrayList;
import model.SanPham;
import model.SanPhamDienTu;
import model.SanPhamTieuDung;

/**
 *
 * @author Nguyen Van ANH Tuan
 */
public class serviceSanpham {

    private final ArrayList<SanPham> ds = new ArrayList<>();

    //Y1
    public void addsp() {
        SanPham sp = new SanPham();
        sp.input();
        ds.add(sp);
    }

    //Y2
    public void hienthi() {
        for (SanPham sp : ds) {
            sp.output();
        }
    }

    //Y6
    public void tim(String key) {
        for (SanPham sp : ds) {
            if (sp.getMaSP().equalsIgnoreCase(key)) {
                sp.output();
                return;
            }
        }
    }

    // Y4
    public void updatesp(String key) {
        for (SanPham sp : ds) {
            if (sp.getMaSP().equalsIgnoreCase(key)) {
                sp.capNhat();
                return;
            }
        }
        System.out.println("Không tìm thấy!");
    }

    public boolean delete(String key) {
        boolean ketQua = ds.removeIf(sp -> sp.getMaSP().equalsIgnoreCase(key));

        if (ketQua) {
            System.out.println("Xóa thành công sản phẩm: " + key);
        } else {
            System.out.println("Không tìm thấy sản phẩm để xóa!");
        }

        return ketQua;
    }

    public void sapxepabc() {
        for (int i = 0; i < ds.size() - 1; i++) {
            for (int j = i + 1; j < ds.size(); j++) {
                if (ds.get(i).getTenSP()
                        .compareToIgnoreCase(ds.get(j).getTenSP()) > 0) {

                    // doi
                    SanPham temp = ds.get(i);
                    ds.set(i, ds.get(j));
                    ds.set(j, temp);
                }
            }
        }

        System.out.println("Sắp xếp thành công");
    }
//

    public void addDt() {
        SanPham sp = new SanPhamDienTu();
        sp.input();
        ds.add(sp);
    }

// sp tieu dung
    public void addTd() {
        SanPham sp = new SanPhamTieuDung();
        sp.input();
        ds.add(sp);
    }
}
