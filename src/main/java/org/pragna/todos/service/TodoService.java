package org.pragna.todos.service;

import java.util.List;
import org.pragna.todos.model.Todo;
import org.springframework.stereotype.Service;

@Service
public class TodoService {
    private List<Todo> todos;

    public List<Todo> getAllTodos() {
        if (todos == null) {
            todos = List.of(
                new Todo(1, "Buy groceries", false),
                new Todo(2, "Walk the dog", true)
            );
        }
        return todos;
    }

    public void addTodo(Todo todo) {
        if (todos == null) {
            todos = new java.util.ArrayList<>();
        }
        todos.add(todo);
    }

    public void updateTodo(int id, Todo updatedTodo) {
        for (int i = 0; i < todos.size(); i++) {
            if (todos.get(i).getId() == id) {
                todos.set(i, updatedTodo);
                return;
            }
        }
    }

    public void deleteTodo(int id) {
        todos.removeIf(todo -> todo.getId() == id);
    }
}
