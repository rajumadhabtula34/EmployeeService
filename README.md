# UC3 – Directory Watch Service

## Objective

Implement Java NIO Watch Service to monitor a directory for file system events.

## Features

* Watch a specified directory.
* Detect file creation events.
* Detect file modification events.
* Detect file deletion events.
* Count the total number of files and directories using `Files.walk()`.

## Technologies Used

* Java
* Java NIO
* WatchService API
* Path API
* Files API
* JUnit 5

## Concepts Covered

* `Path`
* `Paths`
* `WatchService`
* `WatchKey`
* `WatchEvent`
* `StandardWatchEventKinds`
* `Files.walk()`
* Exception Handling
* Infinite Loop (`while(true)`)

## Sample Output

```text
Watching Directory:
C:\EmployeePayroll\PayrollFiles

ENTRY_CREATE : employee.txt
ENTRY_MODIFY : employee.txt
ENTRY_DELETE : employee.txt

Number of Entries : 4
```

## Learning Outcome

This use case demonstrates how Java NIO's Watch Service can monitor a directory in real time for file creation, modification, and deletion events, while also using `Files.walk()` to count directory entries.
