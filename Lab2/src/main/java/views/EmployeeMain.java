/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package views;

import java.util.Scanner;
import models.Employee;
import services.EmployeeService;

/**
 *
 * @author vongk
 */
public class EmployeeMain {

    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();
        Scanner sc = new Scanner(System.in);
        int choice;

        do {
            System.out.println("\n--- MENU QUẢN LÝ NHÂN VIÊN ---");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Hiển thị danh sách");
            System.out.println("3. Tìm theo mã");
            System.out.println("4. Cập nhật lương");
            System.out.println("0. Thoát");
            System.out.print("Chọn chức năng: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Nhập mã: ");
                    String id = sc.nextLine();
                    System.out.print("Nhập tên: ");
                    String name = sc.nextLine();
                    System.out.print("Nhập lương: ");
                    double salary = sc.nextDouble();
                    service.add(new Employee(id, name, salary));
                    break;
                case 2:
                    service.getAll().forEach(System.out::println);
                    break;
                case 3:
                    System.out.print("Nhập mã cần tìm: ");
                    Employee found = service.findById(sc.nextLine());
                    System.out.println(found != null ? found : "Không tìm thấy!");
                    break;
                case 4:
                    System.out.print("Nhập mã cần sửa: ");
                    String uId = sc.nextLine();
                    System.out.print("Lương mới: ");
                    double nSalary = sc.nextDouble();
                    if (service.updateSalary(uId, nSalary)) {
                        System.out.println("Thành công!");
                    } else {
                        System.out.println("Thất bại!");
                    }
                    break;
            }
        } while (choice != 0);
    }
}
