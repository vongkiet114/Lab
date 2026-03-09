/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;
import java.util.ArrayList;
import java.util.Scanner;
import Model.NguoiDung;
import Model.NhaTro;
/**
 *
 * @author ASUS
 */
public class qlnt {
    ArrayList<NguoiDung> dsNguoiDung = new ArrayList<>();
    ArrayList<NhaTro> dsNhaTro = new ArrayList<>();
    Scanner sc = new Scanner(System.in);

    // ================= NGUOI DUNG =================

    public void themNguoiDung() {

        System.out.print("Nhập mã: ");
        String ma = sc.nextLine();

        for (NguoiDung nd : dsNguoiDung) {
            if (nd.getMa().equalsIgnoreCase(ma)) {
                System.out.println("Mã đã tồn tại!");
                return;
            }
        }

        NguoiDung nd = new NguoiDung();

        nd.setMa(ma);

        System.out.print("Tên: ");
        nd.setTen(sc.nextLine());

        System.out.print("Giới tính: ");
        nd.setGioiTinh(sc.nextLine());

        System.out.print("SĐT: ");
        nd.setSoDienThoai(sc.nextLine());

        System.out.print("Địa chỉ: ");
        nd.setDiaChi(sc.nextLine());

        System.out.print("Email: ");
        nd.setEmail(sc.nextLine());

        dsNguoiDung.add(nd);

        System.out.println("Thêm thành công!");
    }

    public void hienThiNguoiDung() {

        if (dsNguoiDung.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        for (NguoiDung nd : dsNguoiDung) {
            nd.inThongTin();
        }
    }

    public void suaNguoiDung() {

        System.out.print("Nhập mã cần sửa: ");
        String ma = sc.nextLine();

        for (NguoiDung nd : dsNguoiDung) {

            if (nd.getMa().equalsIgnoreCase(ma)) {

                System.out.print("Tên mới: ");
                nd.setTen(sc.nextLine());

                System.out.print("Giới tính mới: ");
                nd.setGioiTinh(sc.nextLine());

                System.out.print("SĐT mới: ");
                nd.setSoDienThoai(sc.nextLine());

                System.out.print("Địa chỉ mới: ");
                nd.setDiaChi(sc.nextLine());

                System.out.print("Email mới: ");
                nd.setEmail(sc.nextLine());

                System.out.println("Sửa thành công!");
                return;
            }
        }

        System.out.println("Không tìm thấy!");
    }

    public void xoaNguoiDung() {

        System.out.print("Nhập mã cần xóa: ");
        String ma = sc.nextLine();

        for (int i = 0; i < dsNguoiDung.size(); i++) {

            if (dsNguoiDung.get(i).getMa().equalsIgnoreCase(ma)) {

                dsNguoiDung.remove(i);
                System.out.println("Xóa thành công!");
                return;
            }
        }

        System.out.println("Không tìm thấy!");
    }

    // ================= NHA TRO =================

    public void themNhaTro() {

        System.out.print("Nhập mã nhà trọ: ");
        String ma = sc.nextLine();

        for (NhaTro nt : dsNhaTro) {
            if (nt.getMa().equalsIgnoreCase(ma)) {
                System.out.println("Mã đã tồn tại!");
                return;
            }
        }

        NhaTro nt = new NhaTro();

        nt.setMa(ma);

        System.out.print("Loại hình: ");
        nt.setLoaiHinh(sc.nextLine());

        System.out.print("Diện tích: ");
        nt.setDienTich(sc.nextLine());

        System.out.print("Giá phòng: ");
        nt.setGiaPhong(sc.nextLine());

        System.out.print("Địa chỉ: ");
        nt.setDiaChi(sc.nextLine());

        System.out.print("Mô tả: ");
        nt.setMoTa(sc.nextLine());

        System.out.print("Người đăng tin: ");
        nt.setNguoiDangTin(sc.nextLine());

        System.out.print("Người liên hệ: ");
        nt.setNguoiLienHe(sc.nextLine());

        dsNhaTro.add(nt);

        System.out.println("Thêm thành công!");
    }

    public void hienThiNhaTro() {

        if (dsNhaTro.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }

        for (NhaTro nt : dsNhaTro) {
            nt.inThongTin();
        }
    }

    public void suaNhaTro() {

        System.out.print("Nhập mã cần sửa: ");
        String ma = sc.nextLine();

        for (NhaTro nt : dsNhaTro) {

            if (nt.getMa().equalsIgnoreCase(ma)) {

                System.out.print("Loại hình mới: ");
                nt.setLoaiHinh(sc.nextLine());

                System.out.print("Diện tích mới: ");
                nt.setDienTich(sc.nextLine());

                System.out.print("Giá phòng mới: ");
                nt.setGiaPhong(sc.nextLine());

                System.out.print("Địa chỉ mới: ");
                nt.setDiaChi(sc.nextLine());

                System.out.print("Mô tả mới: ");
                nt.setMoTa(sc.nextLine());

                System.out.println("Sửa thành công!");
                return;
            }
        }

        System.out.println("Không tìm thấy!");
    }

    public void xoaNhaTro() {

        System.out.print("Nhập mã cần xóa: ");
        String ma = sc.nextLine();

        for (int i = 0; i < dsNhaTro.size(); i++) {

            if (dsNhaTro.get(i).getMa().equalsIgnoreCase(ma)) {

                dsNhaTro.remove(i);
                System.out.println("Xóa thành công!");
                return;
            }
        }

        System.out.println("Không tìm thấy!");
    }
}
