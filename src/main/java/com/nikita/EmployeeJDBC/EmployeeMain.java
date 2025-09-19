package com.nikita.EmployeeJDBC;

import java.util.Scanner;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.nikita.EmployeeJDBC.Service.EmployeeService;
import com.nikita.EmployeeJDBC.Service.EmployeeServiceImplimentation;

public class EmployeeMain {

    public static void main(String[] args) {
        ApplicationContext context = 
                new ClassPathXmlApplicationContext("com/nikita/EmployeeJDBC/xml/EmployeeConfig.xml");
        System.out.println("EmployeeConfig File is loaded");

        EmployeeService service = context.getBean(EmployeeServiceImplimentation.class);
        System.out.println("Spring context loaded successfully!");

        Scanner s = new Scanner(System.in);

        while (true) {
            System.out.println("\n========= Employee Menu =========");
            System.out.println("1 : Insert Employee Data");
            System.out.println("2 : Update Employee Data");
            System.out.println("3 : Delete Employee Data");
            System.out.println("4 : Get Employee BY ID");
            System.out.println("5 : Get All Employee Data");
            System.out.println("0 : Exit");
            System.out.print("Enter your choice: ");

            int choice = s.nextInt();

            switch (choice) {
                case 1:
                    service.collectForInsertEmployee();
                    break;
                case 2:
                    service.collectForUpdateEmployee();
                    break;
                case 3:
                    service.collectForDeleteEmployee();
                    break;
                case 4:
                    service.collectionForGetEmployeeById();
                    break;
                case 5:
                    service.collectionForGetAllEmployee();
                    break;
                case 0:
                    System.out.println("Exiting... Goodbye!");
                    s.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice, try again.");
            }
        }
    }
}
