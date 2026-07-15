package com.employeeayroll;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        EmployeePayrollFileService service =
                new EmployeePayrollFileService();

        service.printEmployeePayroll();

        FileOperations operation =
                new FileOperations();

        System.out.println("\nNumber of Entries : "
                + operation.countEntries(
                EmployeePayrollFileService.PAYROLL_FILE));
    }
}
