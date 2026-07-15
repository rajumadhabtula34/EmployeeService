package com.employeeayroll;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

public class EmployeePayRollSeviceTest {

    @Test
    public void givenPayrollFile_WhenRead_ShouldReturnCorrectEntries() {

        EmployeePayrollFileService service =
                new EmployeePayrollFileService();

        service.printEmployeePayroll();

        FileOperations operation =
                new FileOperations();

        long count = operation.countEntries(
                EmployeePayrollFileService.PAYROLL_FILE);

        assertEquals(3, count);
    }
}
