package com.employeeayroll;

public class EmployeePayrollMain {

    public static void main(String[] args) {

        String directory = "PayrollFiles";

        FileOperations operation = new FileOperations();

        System.out.println("Number of Entries : "
                + operation.countEntries(directory));

        DirectoryWatchService watch =
                new DirectoryWatchService();

        watch.watchDirectory(directory);
    }
}
