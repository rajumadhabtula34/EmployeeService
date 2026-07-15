package com.employeeayroll;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        EmployeePayrollFileService service =
                new EmployeePayrollFileService();

        service.analyseEmployeePayroll();
    }
}