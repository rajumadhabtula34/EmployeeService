package com.employeeayroll;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;

public class EmployeePayRollSeviceTest {

    @Test
    public void givenPayrollFile_WhenRead_ShouldReturnThreeEmployees() {

        EmployeePayrollFileService service =
                new EmployeePayrollFileService();

        List<EmployeePayrollData> employees =
                service.readEmployeePayroll();

        assertEquals(3, employees.size());
    }
}