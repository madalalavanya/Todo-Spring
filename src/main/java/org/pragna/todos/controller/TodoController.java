package org.pragna.todos.controller;

import org.springframework.web.bind.annotation.*;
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

  @PostMapping("/add")
  public void addTodo(@RequestBody Todo todo) {
      todoService.addTodo(todo);
  }

  @PutMapping("/update/{id}")
  public void updateTodo(@PathVariable int id, @RequestBody Todo todo) {
    todoService.updateTodo(id, todo);
  }

  @DeleteMapping("/delete/{id}")
  public void deleteTodo(@PathVariable int id) {
    todoService.deleteTodo(id);
  }
}
