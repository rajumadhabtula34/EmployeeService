package com.employeeayroll;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class EmployeePayrollFileService {

    public static final String PAYROLL_FILE = "PayrollFiles/payroll.txt";

    public List<EmployeePayrollData> readEmployeePayroll() {

        List<EmployeePayrollData> employeeList = new ArrayList<>();

        try (BufferedReader br =
                new BufferedReader(new FileReader(PAYROLL_FILE))) {

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int id = Integer.parseInt(data[0]);
                String name = data[1];
                double salary = Double.parseDouble(data[2]);

                employeeList.add(
                        new EmployeePayrollData(id, name, salary));
            }

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        return employeeList;
    }

    public void analyseEmployeePayroll() {

        List<EmployeePayrollData> employeeList = readEmployeePayroll();

        System.out.println("Number of Employees : "
                + employeeList.size());

        double totalSalary = employeeList.stream()
                .mapToDouble(EmployeePayrollData::getSalary)
                .sum();

        System.out.println("Total Salary : "
                + totalSalary);

        double averageSalary = employeeList.stream()
                .mapToDouble(EmployeePayrollData::getSalary)
                .average()
                .orElse(0);

        System.out.println("Average Salary : "
                + averageSalary);

        double maxSalary = employeeList.stream()
                .mapToDouble(EmployeePayrollData::getSalary)
                .max()
                .orElse(0);

        System.out.println("Maximum Salary : "
                + maxSalary);

        double minSalary = employeeList.stream()
                .mapToDouble(EmployeePayrollData::getSalary)
                .min()
                .orElse(0);

        System.out.println("Minimum Salary : "
                + minSalary);
    }

	public void printEmployeePayroll() {
		// TODO Auto-generated method stub
		
	}
}