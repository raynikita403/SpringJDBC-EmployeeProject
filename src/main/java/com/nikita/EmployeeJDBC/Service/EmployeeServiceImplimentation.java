package com.nikita.EmployeeJDBC.Service;

import java.util.List;
import java.util.Scanner;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.nikita.EmployeeJDBC.DAO.EmployeeDAO;
import com.nikita.EmployeeJDBC.Entity.EmployeeEntity;

@Component
public class EmployeeServiceImplimentation implements EmployeeService {

    @Autowired
    private EmployeeDAO dao; // DAO bean stays autowired

    private Scanner sc = new Scanner(System.in); // use a single Scanner

    @Override
    public void collectForInsertEmployee() {
        System.out.println("Enter Employee Id : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Employee Name : ");
        String name = sc.nextLine();

        System.out.println("Enter Employee Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Employee Location : ");
        String location = sc.nextLine();

        // create new EmployeeEntity instance
        EmployeeEntity e = new EmployeeEntity();
        e.setEmpId(id);
        e.setEmpName(name);
        e.setEmpAge(age);
        e.setEmpLocation(location);

        dao.insertEmployee(e);
    }

    @Override
    public void collectForUpdateEmployee() {
        System.out.println("Enter Employee Id : ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Employee Name : ");
        String name = sc.nextLine();

        System.out.println("Enter Employee Age : ");
        int age = sc.nextInt();
        sc.nextLine();

        System.out.println("Enter Employee Location : ");
        String location = sc.nextLine();

        EmployeeEntity e = new EmployeeEntity();
        e.setEmpId(id);
        e.setEmpName(name);
        e.setEmpAge(age);
        e.setEmpLocation(location);

        dao.updateEmployee(e);
    }

    @Override
    public void collectForDeleteEmployee() {
        System.out.println("Enter Employee Id : ");
        int id = sc.nextInt();
        sc.nextLine();

        dao.deleteEmployee(id);
    }

    @Override
    public void collectionForGetEmployeeById() {
        System.out.println("Enter Employee Id : ");
        int id = sc.nextInt();
        sc.nextLine();

        EmployeeEntity e = dao.getEmployeeById(id);
        if (e != null) {
            System.out.println(e);
        } else {
            System.out.println("Employee with ID " + id + " not found.");
        }
    }

    @Override
    public void collectionForGetAllEmployee() {
        List<EmployeeEntity> employees = dao.getAllEmployees();
        if (employees.isEmpty()) {
            System.out.println("No employees found.");
        } else {
            employees.forEach(System.out::println);
        }
    }
}
