/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package view;

import model.SanPham;
import service.serviceSanpham;
import java.util.Scanner;


/**
 *
 * @author Nguyen Van ANH Tuan
 */
public class ASM_BBG {
public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        serviceSanpham sv = new serviceSanpham();

        while (true) {
            System.out.println("\nMENU QUẢN LÝ SẢN PHẨM");
            System.out.println("1. Thêm sản phẩm thường");
            System.out.println("2. Thêm sản phẩm điện tử");
            System.out.println("3. Thêm sản phẩm tiêu dùng");
            System.out.println("4. Hiện thị danh sách sản phẩm");
            System.out.println("5. Tìm sản phẩm theo mã");
            System.out.println("6. Cập nhật sản phẩm");
            System.out.println("7. Xóa sản phẩm");
            System.out.println("8. Sắp xếp sản phẩm theo tên");
            System.out.println("0. Thoát");
            System.out.println("----------------------------");
            System.out.print("Chọn chức năng: ");

            int chon = sc.nextInt();
            sc.nextLine(); 

            switch(chon) {
                case 1:
                    sv.addsp();
                    break;

                case 2:
                    sv.addDt();
                    break;

                case 3:
                    sv.addTd();
                    break;

                case 4:
                    sv.hienthi();
                    break;

                case 5:
                    System.out.print("Nhập mã sản phẩm cần tìm: ");
                    sv.tim(sc.nextLine());
                    break;

                case 6:
                    System.out.print("Nhập mã sản phẩm cần cập nhật: ");
                    sv.updatesp(sc.nextLine());
                    break;

                case 7:
                    System.out.print("Nhập mã sản phẩm cần xóa: ");
                    sv.delete(sc.nextLine());
                    break;

                case 8:
                    sv.sapxepabc();
                    break;

                case 0:
                    System.out.println("Kết thúc chương trình!");
                    return;

                default:
                    System.out.println("Lựa chọn không hợp lệ, vui lòng chọn lại!");
            }
        }
    }
}
