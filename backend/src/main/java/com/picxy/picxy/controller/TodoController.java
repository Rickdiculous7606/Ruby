package com.ruby.ruby.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.ruby.ruby.dto.CreateTodoRequest;
import com.ruby.ruby.dto.UpdateTodoRequest;
import com.ruby.ruby.model.Todo;
import com.ruby.ruby.service.TodoService;

import jakarta.validation.Valid;

@Validated
@RestController
@RequestMapping("/api/todos")
public class TodoController {

	private final TodoService todoService;

	public TodoController(TodoService todoService) {
		this.todoService = todoService;
	}

	@GetMapping
	public List<Todo> getTodos() {
		return todoService.getAllTodos();
	}

	@PostMapping
	@ResponseStatus(HttpStatus.CREATED)
	public Todo createTodo(@Valid @RequestBody CreateTodoRequest request) {
		return todoService.createTodo(request);
	}

	@PutMapping("/{id}")
	public Todo updateTodo(@PathVariable Long id, @Valid @RequestBody UpdateTodoRequest request) {
		return todoService.updateTodo(id, request);
	}

	@PatchMapping("/{id}/toggle")
	public Todo toggleTodo(@PathVariable Long id) {
		return todoService.toggleTodo(id);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	public void deleteTodo(@PathVariable Long id) {
		todoService.deleteTodo(id);
	}
}
