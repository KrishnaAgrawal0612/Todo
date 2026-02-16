package com.example.todo.service;

import com.example.todo.model.TodoModel;
import com.example.todo.repository.TodoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TodoService {
    private final TodoRepository todoRepository;
    public TodoService(TodoRepository todoRepository){
        this.todoRepository=todoRepository;
    }
    public TodoModel createTodo(String title,String description,String email){
        TodoModel todo=new TodoModel();
        todo.setTitle(title);
        todo.setDescription(description);
        todo.setCompleted(false);
        todo.setUserEmail(email);
        return todoRepository.save(todo);
    }
    public List<TodoModel> getUserTodos(String email){
        return todoRepository.findByUserEmail(email);
    }
    public void deleteTodo(String id,String email){
        TodoModel todo=todoRepository.findById(id)
                .orElseThrow(()-> new RuntimeException("Todo not fount"));
        if (!todo.getUserEmail().equals(email)) {
            throw new RuntimeException("Not authorized");
        }

        todoRepository.deleteById(id);
    }
}
