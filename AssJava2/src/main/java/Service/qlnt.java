/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import java.util.ArrayList;
import java.util.Scanner;
import Model.NguoiDung;
import Model.NhaTro;
import Model.TrangThaiPhong;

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

        System.out.print("Giới tính (Nam/Nữ): ");
        nd.setGioiTinh(nhapGioiTinh());

        System.out.print("SĐT: ");
        nd.setSoDienThoai(nhapSoDienThoai());

        System.out.print("Địa chỉ: ");
        nd.setDiaChi(sc.nextLine());

        System.out.print("Email: ");
        nd.setEmail(nhapEmail());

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

                System.out.print("Giới tính mới (Nam/Nữ): ");
                nd.setGioiTinh(nhapGioiTinh());

                System.out.print("SĐT mới: ");
                nd.setSoDienThoai(nhapSoDienThoai());

                System.out.print("Địa chỉ mới: ");
                nd.setDiaChi(sc.nextLine());

                System.out.print("Email mới: ");
                nd.setEmail(nhapEmail());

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

        System.out.print("Tình trạng phòng (1 - Trống, 2 - Đã thuê): ");
        try {
            int chonTT = Integer.parseInt(sc.nextLine());
            if (chonTT == 2) {
                nt.setTrangThai(TrangThaiPhong.DA_THUE);
            } else {
                nt.setTrangThai(TrangThaiPhong.TRONG);
            }
        } catch (NumberFormatException e) {
            System.out.println("Nhập sai định dạng số! Tự động set trạng thái là TRỐNG.");
            nt.setTrangThai(TrangThaiPhong.TRONG);
        }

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

                System.out.print("Người đăng tin mới: ");
                nt.setNguoiDangTin(sc.nextLine());

                System.out.print("Người liên hệ mới: ");
                nt.setNguoiLienHe(sc.nextLine());

                System.out.print("Tình trạng phòng mới (1 - Trống, 2 - Đã thuê): ");
                try {
                    int chonTT = Integer.parseInt(sc.nextLine());
                    if (chonTT == 2) {
                        nt.setTrangThai(TrangThaiPhong.DA_THUE);
                    } else if (chonTT == 1) {
                        nt.setTrangThai(TrangThaiPhong.TRONG);
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Nhập sai định dạng! Giữ nguyên trạng thái cũ.");
                }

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

    private String nhapSoDienThoai() {
        String sdt;
        while (true) {
            sdt = sc.nextLine();

            if (sdt.matches("^0\\d{9}$")) {
                return sdt;
            } else {
                System.out.print("❌ SĐT không hợp lệ (Phải bắt đầu bằng số 0 và có 10 số). Nhập lại SĐT: ");
            }
        }
    }

    private String nhapEmail() {
        String email;
        while (true) {
            email = sc.nextLine();

            if (email.matches("^[\\w-\\.]+@([\\w-]+\\.)+[\\w-]{2,4}$")) {
                return email;
            } else {
                System.out.print("❌ Email không hợp lệ (Ví dụ đúng: abc@gmail.com). Nhập lại Email: ");
            }
        }
    }

    private String nhapGioiTinh() {
        String gt;
        while (true) {
            gt = sc.nextLine();
            // Kiểm tra xem chữ nhập vào có phải là "nam" hoặc "nữ" không (không phân biệt hoa thường)
            if (gt.equalsIgnoreCase("Nam") || gt.equalsIgnoreCase("Nữ")) {
                // Tùy chọn: Chuẩn hóa chữ cái đầu luôn viết hoa (Nam/Nữ) cho đẹp
                return gt.substring(0, 1).toUpperCase() + gt.substring(1).toLowerCase();
            } else {
                System.out.print("❌ Giới tính không hợp lệ (Chỉ nhập Nam hoặc Nữ). Nhập lại giới tính: ");
            }
        }
    }

    public void hienThiPhongTrong() {
        System.out.println("\n=== DANH SÁCH PHÒNG ĐANG TRỐNG ===");
        boolean coPhong = false;

        // Nếu bạn dùng Map: thay dsNhaTro thành mapNhaTro.values()
        for (NhaTro nt : dsNhaTro) {
            // Đây là cách sử dụng Enum để kiểm tra (so sánh trực tiếp bằng ==)
            if (nt.getTrangThai() == Model.TrangThaiPhong.TRONG) {
                nt.inThongTin();
                coPhong = true;
            }
        }

        if (!coPhong) {
            System.out.println("Hiện tại không có phòng nào trống!");
        }
    }
}
