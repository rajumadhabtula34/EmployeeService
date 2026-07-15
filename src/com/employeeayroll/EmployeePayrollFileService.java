package com.employeeayroll;


import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class EmployeePayrollFileService {

    public static final String PAYROLL_FILE = "PayrollFiles/payroll.txt";

    public void writeEmployeePayroll(List<EmployeePayrollData> employeeList) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PAYROLL_FILE))) {

            for (EmployeePayrollData employee : employeeList) {
                bw.write(employee.toString());
                bw.newLine();
            }

            System.out.println("Employee Payroll written successfully.");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}