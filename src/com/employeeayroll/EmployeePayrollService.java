package com.employeeayroll;

import java.util.Scanner;

public class EmployeePayrollService {

    private Scanner scanner = new Scanner(System.in);

    public EmployeePayrollData readEmployeePayrollData() {

        System.out.print("Enter Employee ID: ");
        int id = scanner.nextInt();
        scanner.nextLine(); // Consume newline

        System.out.print("Enter Employee Name: ");
        String name = scanner.nextLine();

        System.out.print("Enter Employee Salary: ");
        double salary = scanner.nextDouble();

        return new EmployeePayrollData(id, name, salary);
    }

    public void writeEmployeePayrollData(EmployeePayrollData employee) {
        System.out.println("\nEmployee Payroll Details");
        System.out.println("-------------------------");
        System.out.println(employee);
    }
}
