/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Repository;

import Models.Student;
import connect.DBConnect;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author vongk
 */
public class StudentRepository {
    
    // Lấy toàn bộ danh sách sinh viên
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        String sql = "SELECT * FROM student";
        
        try (Connection conn = DBConnect.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                Student st = new Student();
                st.setStudentId(rs.getInt("student_id"));
                st.setStudentName(rs.getString("student_name"));
                st.setGender(rs.getString("gender"));
                st.setGpa(rs.getFloat("gpa"));
                list.add(st);
            }
        } catch (SQLException e) {
            System.out.println("Lỗi truy vấn danh sách sinh viên: " + e.getMessage());
        }
        return list;
    }
}
