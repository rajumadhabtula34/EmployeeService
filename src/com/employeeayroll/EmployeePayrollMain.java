package com.employeeayroll;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        EmployeePayrollService service = new EmployeePayrollService();

        EmployeePayrollData employee = service.readEmployeePayrollData();

        service.writeEmployeePayrollData(employee);
    }
}
