package com.employeeayroll;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        FileOperations operation = new FileOperations();

        String directory = "PayrollFiles";
        String file = "PayrollFiles/employee.txt";

        operation.createDirectory(directory);

        operation.createEmptyFile(file);

        operation.checkFileExists(file);

        operation.listFilesAndDirectories(".");

        operation.listFilesWithExtension(".", ".java");

        operation.deleteFile(file);

        operation.checkFileExists(file);
    }
}
