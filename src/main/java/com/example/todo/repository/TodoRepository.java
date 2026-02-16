package com.example.todo.repository;

import com.example.todo.model.TodoModel;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface TodoRepository extends MongoRepository<TodoModel,String> {
    List<TodoModel> findByUserEmail(String userEmail);
}
