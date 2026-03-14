/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package services;

import java.util.ArrayList;
import java.util.List;
import models.Employee;

/**
 *
 * @author vongk
 */
public class EmployeeService {

    private List<Employee> list = new ArrayList<>();

    public void add(Employee emp) {
        list.add(emp);
    }

    public List<Employee> getAll() {
        return list;
    }

    public Employee findById(String id) {
        for (Employee e : list) {
            if (e.getId().equalsIgnoreCase(id)) {
                return e;
            }
        }
        return null;
    }

    public boolean updateSalary(String id, double newSalary) {
        Employee emp = findById(id);
        if (emp != null) {
            emp.setSalary(newSalary);
            return true;
        }
        return false;
    }
}
