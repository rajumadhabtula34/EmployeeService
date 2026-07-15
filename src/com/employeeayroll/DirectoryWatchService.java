package com.employeeayroll;

import java.io.IOException;
import java.nio.file.*;
import static java.nio.file.StandardWatchEventKinds.*;

public class DirectoryWatchService {

    public void watchDirectory(String directoryPath) {

        try {
            Path path = Paths.get(directoryPath);

            WatchService watchService = FileSystems.getDefault().newWatchService();

            path.register(watchService, ENTRY_CREATE, ENTRY_DELETE, ENTRY_MODIFY);

            System.out.println("Watching Directory: " + path.toAbsolutePath());

            while (true) {

                WatchKey key = watchService.take();

                for (WatchEvent<?> event : key.pollEvents()) {

                    WatchEvent.Kind<?> kind = event.kind();

                    Path fileName = (Path) event.context();

                    System.out.println(kind.name() + " : " + fileName);
                }

                boolean valid = key.reset();

                if (!valid) {
                    break;
                }
            }

        } catch (IOException | InterruptedException e) {
            System.out.println(e.getMessage());
        }
    }
}