# UC4 – Store Employee Payroll into a File

## Objective

Implement the Employee Payroll Service to store employee payroll details in a file using Java IO.

## Features

* Create employee payroll objects.
* Write employee details to a payroll file.
* Store one employee record per line.
* Count the number of records written to verify the operation.
* Validate the functionality using JUnit test cases.

## Technologies Used

* Java
* Java IO (`FileWriter`, `BufferedWriter`)
* Java Collections (`List`, `ArrayList`)
* Java NIO (`Files.lines()`)
* JUnit 5

## Concepts Covered

* File Writing
* BufferedWriter
* FileWriter
* Try-with-Resources
* Collections
* Object-Oriented Programming
* Stream API (`Files.lines()`)
* JUnit Assertions

## Sample Output

```text
Employee Payroll written successfully.
Number of Entries : 3
```

## Learning Outcome

This use case demonstrates how to write multiple employee payroll records to a text file using Java IO and verify the write operation by counting the number of records stored in the file.
