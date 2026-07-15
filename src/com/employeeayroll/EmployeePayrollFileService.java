package com.employeeayroll;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class EmployeePayrollFileService {

    public static final String PAYROLL_FILE = "PayrollFiles/payroll.txt";

    // UC4 Method
    public void writeEmployeePayroll(List<EmployeePayrollData> employeeList) {

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(PAYROLL_FILE))) {

            for (EmployeePayrollData employee : employeeList) {
                bw.write(employee.toString());
                bw.newLine();
            }

            System.out.println("Employee Payroll Written Successfully");

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    // UC5 Method
    public void printEmployeePayroll() {

        try (BufferedReader br =
                new BufferedReader(new FileReader(PAYROLL_FILE))) {

            String line;

            System.out.println("Employee Payroll Details\n");

            while ((line = br.readLine()) != null) {

                System.out.println(line);

            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }
}