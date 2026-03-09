/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package java1.assjava2;
import Service.qlnt;
import java.util.Scanner;
/**
 *
 * @author ASUS
 */
public class AssJava2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        qlnt service = new qlnt();

        while (true) {

            System.out.println("\n========= QUẢN LÝ NHÀ TRỌ =========");
            System.out.println("1. Thêm người dùng");
            System.out.println("2. Hiển thị người dùng");
            System.out.println("3. Sửa người dùng");
            System.out.println("4. Xóa người dùng");
            System.out.println("5. Thêm nhà trọ");
            System.out.println("6. Hiển thị nhà trọ");
            System.out.println("7. Sửa nhà trọ");
            System.out.println("8. Xóa nhà trọ");
            System.out.println("0. Thoát");

            System.out.print("Chọn chức năng: ");
            int chon = Integer.parseInt(sc.nextLine());

            switch (chon) {

                case 1:
                    service.themNguoiDung();
                    break;

                case 2:
                    service.hienThiNguoiDung();
                    break;

                case 3:
                    service.suaNguoiDung();
                    break;

                case 4:
                    service.xoaNguoiDung();
                    break;

                case 5:
                    service.themNhaTro();
                    break;

                case 6:
                    service.hienThiNhaTro();
                    break;

                case 7:
                    service.suaNhaTro();
                    break;

                case 8:
                    service.xoaNhaTro();
                    break;

                case 0:
                    System.out.println("Thoát chương trình!");
                    return;

                default:
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }

        }

    }

}
