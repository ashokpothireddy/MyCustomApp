package com.todo;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.io.IOException;

@Controller
public class TodoController {
    private final TodoService service;

    public TodoController(TodoService service) { this.service = service; }

    @GetMapping("/")
    public String index(Model model) throws IOException {
        model.addAttribute("tasks", service.getTasks());
        return "todo";
    }

    @PostMapping("/add")
    public String add(@RequestParam String task) throws IOException {
        if (!task.isBlank()) service.addTask(task);
        return "redirect:/";
    }
}
