package com.employeeayroll;

import java.io.File;
import java.io.IOException;

public class FileOperations {

    public void checkFileExists(String path) {
        File file = new File(path);

        if (file.exists()) {
            System.out.println("File exists.");
        } else {
            System.out.println("File does not exist.");
        }
    }

    public void deleteFile(String path) {
        File file = new File(path);

        if (file.exists()) {
            if (file.delete()) {
                System.out.println("File deleted successfully.");
            } else {
                System.out.println("Unable to delete file.");
            }
        } else {
            System.out.println("File does not exist.");
        }
    }

    public void createDirectory(String path) {
        File directory = new File(path);

        if (!directory.exists()) {
            if (directory.mkdir()) {
                System.out.println("Directory created successfully.");
            } else {
                System.out.println("Failed to create directory.");
            }
        } else {
            System.out.println("Directory already exists.");
        }
    }

    public void createEmptyFile(String path) {
        File file = new File(path);

        try {
            if (file.createNewFile()) {
                System.out.println("File created successfully.");
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            System.out.println(e.getMessage());
        }
    }

    public void listFilesAndDirectories(String path) {
        File folder = new File(path);

        File[] files = folder.listFiles();

        if (files != null) {
            System.out.println("\nFiles and Directories:");

            for (File file : files) {
                System.out.println(file.getName());
            }
        }
    }

    public void listFilesWithExtension(String path, String extension) {
        File folder = new File(path);

        File[] files = folder.listFiles();

        if (files != null) {
            System.out.println("\nFiles with " + extension + " extension:");

            for (File file : files) {
                if (file.isFile() && file.getName().endsWith(extension)) {
                    System.out.println(file.getName());
                }
            }
        }
    }
}
