/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package Main;

import Models.Student;
import Models.Tree;
import Repository.StudentRepository;
import Repository.TreeRepository;
import java.util.List;

/**
 *
 * @author vongk
 */
public class Lab06 {

    public static void main(String[] args) {
        StudentRepository studentRepo = new StudentRepository();
        TreeRepository treeRepo = new TreeRepository();

        System.out.println("--- DANH SÁCH SINH VIÊN ---");
        List<Student> students = studentRepo.getAllStudents();
        for (Student st : students) {
            System.out.println(st);
        }

        System.out.println("\n--- DANH SÁCH TREE ---");
        List<Tree> trees = treeRepo.getAllTrees();
        for (Tree t : trees) {
            System.out.println(t);
        }
    }
}
