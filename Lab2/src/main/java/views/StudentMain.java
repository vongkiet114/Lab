/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package views;

import java.util.ArrayList;
import java.util.List;
import models.Student;
import models.StudentType;
import services.StudentService;

/**
 *
 * @author vongk
 */
public class StudentMain {

    public static void main(String[] args) {
        StudentService service = new StudentService();


        service.addStudent(new Student("PH01", "An", StudentType.REGULAR));
        service.addStudent(new Student("PH02", "Bình", StudentType.PART_TIME));
        service.addStudent(new Student("PH03", "Chi", StudentType.INTERNATIONAL));
        service.addStudent(new Student("PH04", "Danh", StudentType.REGULAR));
        service.addStudent(new Student("PH05", "Em", StudentType.PART_TIME));
        service.addStudent(new Student("PH06", "Giang", StudentType.REGULAR));


        System.out.println("--- TẤT CẢ SINH VIÊN ---");
        service.getAll().forEach(System.out::println);


        System.out.println("\n--- DANH SÁCH THEO LOẠI ---");
        for (StudentType type : StudentType.values()) {
            System.out.println(">> Loại " + type + ":");
            service.getStudentsByType(type).forEach(s -> System.out.println("   " + s));
        }


        System.out.println("\n--- THỐNG KÊ ---");
        for (StudentType type : StudentType.values()) {
            System.out.println(type + ": " + service.countByType(type));
        }
    }
}
