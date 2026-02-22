package com.todo;

import org.springframework.stereotype.Service;
import java.io.*;
import java.nio.file.*;
import java.util.*;

@Service
public class TodoService {
    private final String FILE_PATH = "tasks.txt";

    public List<String> getTasks() throws IOException {
        Path path = Paths.get(FILE_PATH);
        return Files.exists(path) ? Files.readAllLines(path) : new ArrayList<>();
    }

    public void addTask(String task) throws IOException {
        Files.write(Paths.get(FILE_PATH), List.of(task), 
                    StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
