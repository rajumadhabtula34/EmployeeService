package com.employeeayroll;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class FileOperations {

    public long countEntries(String directoryPath) {

        try {
            Path path = Paths.get(directoryPath);

            return Files.walk(path).count();

        } catch (IOException e) {
            System.out.println(e.getMessage());
        }

        return 0;
    }
}