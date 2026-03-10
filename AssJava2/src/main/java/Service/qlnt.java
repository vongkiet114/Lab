/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Service;

import Exception.TrungMaException;
import java.util.Scanner;
import Model.NguoiDung;
import Model.NhaTro;
import Model.TrangThaiPhong;
import java.util.HashMap;
import java.util.Map;

/**
 *
 * @author ASUS
 */
public class qlnt {

    Map<String, NguoiDung> mapNguoiDung = new HashMap<>();
    Map<String, NhaTro> mapNhaTro = new HashMap<>();
    Scanner sc = new Scanner(System.in);

    // ================= NGUOI DUNG =================
    public void themNguoiDung() {
        System.out.print("Nhập mã: ");
        String ma = sc.nextLine().toLowerCase(); // Chuyển về chữ thường để không phân biệt hoa thường

        try {
            // KIỂM TRA TRÙNG MÃ BẰNG EXCEPTION
            if (mapNguoiDung.containsKey(ma)) {
                throw new TrungMaException("❌ Lỗi: Mã người dùng đã tồn tại!");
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

            // Lưu vào Map
            mapNguoiDung.put(ma, nd);
            System.out.println("✅ Thêm thành công!");

        } catch (TrungMaException e) {
            System.out.println(e.getMessage());
        }
    }

    public void hienThiNguoiDung() {
        if (mapNguoiDung.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        for (NguoiDung nd : mapNguoiDung.values()) {
            nd.inThongTin();
        }
    }

    public void suaNguoiDung() {
        System.out.print("Nhập mã cần sửa: ");
        String ma = sc.nextLine().toLowerCase();

        // Tìm kiếm cực nhanh bằng Map
        if (mapNguoiDung.containsKey(ma)) {
            NguoiDung nd = mapNguoiDung.get(ma);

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

            System.out.println("✅ Sửa thành công!");
        } else {
            System.out.println("❌ Không tìm thấy!");
        }
    }

    public void xoaNguoiDung() {
        System.out.print("Nhập mã cần xóa: ");
        String ma = sc.nextLine().toLowerCase();

        // Xóa bằng Map không cần dùng vòng lặp for
        if (mapNguoiDung.remove(ma) != null) {
            System.out.println("✅ Xóa thành công!");
        } else {
            System.out.println("❌ Không tìm thấy!");
        }
    }

    // ================= NHA TRO =================
    public void themNhaTro() {
        System.out.print("Nhập mã nhà trọ: ");
        String ma = sc.nextLine().toLowerCase();

        try {
            // KIỂM TRA TRÙNG MÃ BẰNG EXCEPTION
            if (mapNhaTro.containsKey(ma)) {
                throw new TrungMaException("❌ Lỗi: Mã nhà trọ đã tồn tại!");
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

            System.out.print("Mã Người đăng tin (Mã người dùng): ");
            String maNguoiDang = sc.nextLine().toLowerCase();
            nt.setNguoiDangTin(maNguoiDang);

            // LIÊN KẾT 1-N: Thêm nhà trọ này vào danh sách của Người Dùng
            if (mapNguoiDung.containsKey(maNguoiDang)) {
                mapNguoiDung.get(maNguoiDang).themNhaTroSohuu(nt);
            } else {
                System.out.println("⚠️ Cảnh báo: Mã người dùng này chưa có trong hệ thống!");
            }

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

            mapNhaTro.put(ma, nt);
            System.out.println("✅ Thêm thành công!");

        } catch (TrungMaException e) {
            System.out.println(e.getMessage());
        }
    }

    public void hienThiNhaTro() {
        if (mapNhaTro.isEmpty()) {
            System.out.println("Danh sách rỗng!");
            return;
        }
        for (NhaTro nt : mapNhaTro.values()) {
            nt.inThongTin();
        }
    }

    public void suaNhaTro() {
        System.out.print("Nhập mã cần sửa: ");
        String ma = sc.nextLine().toLowerCase();

        if (mapNhaTro.containsKey(ma)) {
            NhaTro nt = mapNhaTro.get(ma);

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

            System.out.println("✅ Sửa thành công!");
        } else {
            System.out.println("❌ Không tìm thấy!");
        }
    }

    public void xoaNhaTro() {
        System.out.print("Nhập mã cần xóa: ");
        String ma = sc.nextLine().toLowerCase();

        if (mapNhaTro.remove(ma) != null) {
            System.out.println("✅ Xóa thành công!");
        } else {
            System.out.println("❌ Không tìm thấy!");
        }
    }

    public void hienThiPhongTrong() {
        System.out.println("\n=== DANH SÁCH PHÒNG ĐANG TRỐNG ===");
        boolean coPhong = false;

        for (NhaTro nt : mapNhaTro.values()) {
            if (nt.getTrangThai() == Model.TrangThaiPhong.TRONG) {
                nt.inThongTin();
                coPhong = true;
            }
        }

        if (!coPhong) {
            System.out.println("Hiện tại không có phòng nào trống!");
        }
    }

    // ================= CÁC HÀM KIỂM TRA ĐỊNH DẠNG =================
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
            if (gt.equalsIgnoreCase("Nam") || gt.equalsIgnoreCase("Nữ")) {
                return gt.substring(0, 1).toUpperCase() + gt.substring(1).toLowerCase();
            } else {
                System.out.print("❌ Giới tính không hợp lệ (Chỉ nhập Nam hoặc Nữ). Nhập lại giới tính: ");
            }
        }
    }
}
