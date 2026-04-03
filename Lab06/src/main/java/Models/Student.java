/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Models;

/**
 *
 * @author vongk
 */
public class Student {
    private int studentId;
    private String studentName;
    private String gender;
    private float gpa;

    // Constructors
    public Student() {}

    public Student(int studentId, String studentName, String gender, float gpa) {
        this.studentId = studentId;
        this.studentName = studentName;
        this.gender = gender;
        this.gpa = gpa;
    }

    // Getters and Setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    public String getStudentName() { return studentName; }
    public void setStudentName(String studentName) { this.studentName = studentName; }
    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }
    public float getGpa() { return gpa; }
    public void setGpa(float gpa) { this.gpa = gpa; }

    @Override
    public String toString() {
        return "Student{" + "id=" + studentId + ", name='" + studentName + '\'' +
               ", gender='" + gender + '\'' + ", gpa=" + gpa + '}';
    }
}
