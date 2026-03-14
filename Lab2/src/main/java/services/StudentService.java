/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import java.util.ArrayList;
import java.util.List;
import models.Student;
import models.StudentType;

/**
 *
 * @author vongk
 */
public class StudentService {

    private List<Student> list = new ArrayList<>();

    public void addStudent(Student s) {
        list.add(s);
    }

    public List<Student> getAll() {
        return list;
    }

    public List<Student> getStudentsByType(StudentType type) {
        List<Student> result = new ArrayList<>();
        for (Student s : list) {
            if (s.getType() == type) {
                result.add(s);
            }
        }
        return result;
    }

    public long countByType(StudentType type) {
        return list.stream().filter(s -> s.getType() == type).count();
    }
}
