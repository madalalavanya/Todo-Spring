package org.pragna.todos.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;
import org.pragna.todos.model.Todo;
import org.pragna.todos.service.TodoService;
import java.util.List;

@RestController
public class TodoController {
  private final TodoService todoService;

  public TodoController(TodoService todoService) {
    this.todoService = todoService;
  }

  @GetMapping({"/"}) 
   public List<Todo> getTodos() {
        return todoService.getAllTodos();
   }

  @PostMapping({"/add"})
   public void addTodo() {
   }

  @PutMapping({"/update"})
   public void updateTodo() {
   }  

  @DeleteMapping({"/delete"})
   public void deleteTodo() {
   }

}
