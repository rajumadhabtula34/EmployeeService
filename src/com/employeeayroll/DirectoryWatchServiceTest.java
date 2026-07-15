package com.employeeayroll;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class DirectoryWatchServiceTest {

    @Test
    public void givenDirectory_WhenCounted_ShouldReturnEntries() {

        FileOperations operation = new FileOperations();

        long count = operation.countEntries("PayrollFiles");

        assertTrue(count >= 1);
    }
}
