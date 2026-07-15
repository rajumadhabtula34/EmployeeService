# UC5 – Print Employee Payroll from File

## Objective

Implement the Employee Payroll Service to read employee payroll records from a file and display them on the console.

## Features

* Read employee payroll records from a text file.
* Display each employee record line by line.
* Count the number of records stored in the payroll file.
* Verify the operation using JUnit test cases.

## Technologies Used

* Java
* Java IO (`FileReader`, `BufferedReader`)
* Java NIO (`Files.lines()`)
* JUnit 5

## Concepts Covered

* File Reading
* BufferedReader
* FileReader
* While Loop
* `readLine()`
* Try-with-Resources
* Stream API (`Files.lines()`)
* Exception Handling

## Sample Output

```text
Employee Payroll Details

101,Ram,50000.0
102,Raju,60000.0
103,Kiran,70000.0

Number of Entries : 3
```

## Learning Outcome

This use case demonstrates how to read text files using `BufferedReader`, display employee payroll records, and verify the number of stored records using Java NIO.
