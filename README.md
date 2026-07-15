# UC6 – Read Employee Payroll File for Analysis

## Objective

Implement the Employee Payroll Service to read employee payroll records from a file and perform basic analysis using Java Streams.

## Features

* Read employee payroll records from a text file.
* Convert each record into an `EmployeePayrollData` object.
* Calculate:

  * Number of Employees
  * Total Salary
  * Average Salary
  * Maximum Salary
  * Minimum Salary
* Validate the read operation using JUnit test cases.

## Technologies Used

* Java
* Java IO (`FileReader`, `BufferedReader`)
* Java Collections (`ArrayList`)
* Java Streams
* JUnit 5

## Concepts Covered

* File Reading
* BufferedReader
* String Splitting (`split()`)
* Parsing (`Integer.parseInt()`, `Double.parseDouble()`)
* Collections
* Stream API
* Method References
* Aggregate Operations (`sum`, `average`, `max`, `min`)
* Exception Handling

## Sample Output

```text
Number of Employees : 3
Total Salary : 180000.0
Average Salary : 60000.0
Maximum Salary : 70000.0
Minimum Salary : 50000.0
```

## Learning Outcome

This use case demonstrates how to read structured payroll data from a file, convert it into Java objects, and perform statistical analysis using the Java Stream API.
