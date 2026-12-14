package com.example.todo;

import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/todos")
public class TodoController {
    private final TodoRepository repository;
    public TodoController(TodoRepository repository) { this.repository = repository; }
    @GetMapping public List<Todo> getAll() { return repository.findAll(); }
    @GetMapping("/{id}") public Todo getOne(@PathVariable Long id) {
        return repository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
    }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Todo create(@Valid @RequestBody Todo todo) { todo.setId(null); return repository.save(todo); }
    @PutMapping("/{id}") public Todo update(@PathVariable Long id, @Valid @RequestBody Todo input) {
        Todo todo = repository.findById(id).orElseThrow(() -> new TodoNotFoundException(id));
        todo.setTitle(input.getTitle()); todo.setCompleted(input.isCompleted()); return repository.save(todo);
    }
    @DeleteMapping("/{id}") @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        Todo todo = repository.findById(id).orElseThrow(() -> new TodoNotFoundException(id)); repository.delete(todo);
    }
}
