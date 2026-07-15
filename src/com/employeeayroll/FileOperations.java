package com.employeeayroll;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileOperations {

    public long countEntries(String filePath) {

        try {

            return Files.lines(Paths.get(filePath)).count();

        } catch (IOException e) {

            System.out.println(e.getMessage());
        }

        return 0;
    }
}