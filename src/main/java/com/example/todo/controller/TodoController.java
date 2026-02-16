package com.example.todo.controller;

import com.example.todo.model.TodoModel;
import com.example.todo.service.TodoService;
import com.example.todo.util.jwtUtil;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/todos")
public class TodoController {
    private final TodoService todoService;
    private final jwtUtil jwtUtil;

    public TodoController(TodoService todoService, jwtUtil jwtUtil) {
        this.todoService = todoService;
        this.jwtUtil = jwtUtil;
    }

    @PostMapping
    public TodoModel createTodo(
            @RequestHeader("Authorization") String token,
            @RequestParam String title,
            @RequestParam String description) {

        token = token.replace("Bearer ", "");

        String email = jwtUtil.extractEmail(token);

        return todoService.createTodo(title, description, email);
    }

    @GetMapping
    public List<TodoModel> getTodos(
            @RequestHeader("Authorization") String token) {

        token = token.replace("Bearer ", "");

        String email = jwtUtil.extractEmail(token);

        return todoService.getUserTodos(email);
    }

    @DeleteMapping("/{id}")
    public String deleteTodo(
            @PathVariable String id,
            @RequestHeader("Authorization") String token) {

        token = token.replace("Bearer ", "");

        String email = jwtUtil.extractEmail(token);

        todoService.deleteTodo(id, email);

        return "Deleted successfully";
    }
}