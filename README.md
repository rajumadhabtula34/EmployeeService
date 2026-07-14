# Employee Payroll Service

## Project Overview

Employee Payroll Service is a Java-based application developed to understand **Java IO**, **Java NIO**, **File Handling**, **Watch Service**, and **JUnit Testing**. The project demonstrates how employee payroll data can be read from the console, stored in files, retrieved for analysis, and monitored using Java's File APIs.

The application is implemented incrementally using different use cases, each introducing a new Java IO concept.

---

## Objectives

* Read and write employee payroll details using the console.
* Perform various file operations using Java File API.
* Monitor directories using Java NIO Watch Service.
* Store employee payroll information in files.
* Read payroll information from files.
* Perform basic analysis on employee payroll data.
* Validate file operations using JUnit test cases.

---

## Technologies Used

* Java
* Java IO (`java.io`)
* Java NIO (`java.nio.file`)
* Java Collections
* Java Streams
* JUnit 5
* Eclipse IDE
* Git & GitHub

---

## Project Structure

```text
EmployeePayrollService
│
├── src
│   ├── com.employeepayroll.model
│   │      EmployeePayrollData.java
│   │
│   ├── com.employeepayroll.service
│   │      EmployeePayrollService.java
│   │      EmployeePayrollFileIOService.java
│   │      WatchServiceExample.java
│   │
│   ├── com.employeepayroll.util
│   │      FileUtils.java
│   │
│   └── com.employeepayroll
│          EmployeePayrollMain.java
│
├── test
│      EmployeePayrollServiceTest.java
│      FileOperationTest.java
│
├── payroll-file.txt
├── README.md
└── .gitignore
```

---

# Use Cases

## UC1 – Read and Write Employee Payroll to Console

* Create an Employee Payroll class containing employee ID, name, and salary.
* Read employee details from the console.
* Display employee details on the console.

---

## UC2 – File Operations

Implement Java File API operations such as:

* Check whether a file exists.
* Delete a file.
* Verify file deletion.
* Create a directory.
* Create an empty file.
* List files and directories.
* List files based on extension.

JUnit test cases are written to validate file operations.

---

## UC3 – Watch Service

Create a Watch Service to monitor a directory and its files.

The application detects:

* File creation
* File modification
* File deletion

Also counts the total number of entries inside the monitored directory.

---

## UC4 – Store Employee Payroll in a File

* Create employee payroll objects.
* Write employee details to a payroll file using Java IO.
* Count the number of records to verify successful write operations.

---

## UC5 – Print Employee Payroll

* Read employee payroll data from the payroll file.
* Print all employee records.
* Verify the number of entries stored in the file.

---

## UC5 – Count Number of Entries

Provide functionality to count the total number of employee records present in the payroll file using Java NIO.

---

## UC6 – Read Payroll File for Analysis

Read employee payroll records from the file and perform operations such as:

* Count employees
* Total salary
* Average salary
* Maximum salary
* Minimum salary

---

## JUnit Test Cases

JUnit 5 is used to validate:

* File creation
* File deletion
* Directory creation
* File existence
* Employee payroll write operation
* Employee payroll read operation
* Entry count verification
* File analysis operations

---

## Concepts Covered

* Object-Oriented Programming
* Classes and Objects
* Encapsulation
* Constructors
* Scanner Class
* Java IO
* Java NIO
* File Handling
* BufferedReader
* BufferedWriter
* PrintWriter
* File API
* Files API
* Path API
* WatchService API
* Streams API
* Java Collections
* Exception Handling
* JUnit 5 Testing
* Assertions

---

## Sample Employee Record

```text
Employee ID : 101
Employee Name : Ram Raj
Employee Salary : 50000
```

---

## Learning Outcomes

After completing this project, you will be able to:

* Build Java console applications.
* Work with files and directories using Java IO and NIO.
* Monitor file system events using Watch Service.
* Store and retrieve structured data from files.
* Perform file-based data analysis using Java Streams.
* Write JUnit test cases for file handling applications.
* Organize Java projects using packages and object-oriented design principles.

---

## Future Enhancements

* CSV file support
* JSON serialization using Jackson or Gson
* Database integration using JDBC
* Logging using Log4j or SLF4J
* Employee search and update functionality
* Spring Boot REST API integration

---

## Author

**Ram Raj**

Java Full Stack Developer

---

## Repository Workflow

```text
main
│
└── dev
     ├── uc1-read-write-console
     ├── uc2-file-operations
     ├── uc3-watch-service
     ├── uc4-write-payroll-file
     ├── uc5-print-payroll-file
     ├── uc5-count-entries
     └── uc6-read-analysis
```

Each use case is implemented in a separate feature branch. After testing, the feature branch is merged into the `dev` branch. Once all use cases are completed and verified, the `dev` branch is merged into the `main` branch.
