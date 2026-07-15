package com.employeeayroll;

import java.util.ArrayList;
import java.util.List;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        List<EmployeePayrollData> employeeList = new ArrayList<>();

        employeeList.add(new EmployeePayrollData(101, "Ram", 50000));
        employeeList.add(new EmployeePayrollData(102, "Raju", 60000));
        employeeList.add(new EmployeePayrollData(103, "Kiran", 70000));

        EmployeePayrollFileService service = new EmployeePayrollFileService();

        service.writeEmployeePayroll(employeeList);

        FileOperations operation = new FileOperations();

        System.out.println("Number of Entries : "
                + operation.countEntries(EmployeePayrollFileService.PAYROLL_FILE));
    }
}
