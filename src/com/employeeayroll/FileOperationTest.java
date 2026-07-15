package com.employeeayroll;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import java.io.IOException;

import org.junit.jupiter.api.Test;

public class FileOperationTest {

    @Test
    public void givenFile_WhenCreated_ShouldExist() throws IOException {

        File file = new File("test.txt");

        file.createNewFile();

        assertTrue(file.exists());

        file.delete();
    }

    @Test
    public void givenFile_WhenDeleted_ShouldNotExist() throws IOException {

        File file = new File("delete.txt");

        file.createNewFile();

        file.delete();

        assertFalse(file.exists());
    }

    @Test
    public void givenDirectory_WhenCreated_ShouldExist() {

        File directory = new File("TestDirectory");

        directory.mkdir();

        assertTrue(directory.exists());

        directory.delete();
    }
}
