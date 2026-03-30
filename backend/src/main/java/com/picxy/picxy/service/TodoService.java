package com.ruby.ruby.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ruby.ruby.dto.CreateTodoRequest;
import com.ruby.ruby.dto.UpdateTodoRequest;
import com.ruby.ruby.model.Todo;
import com.ruby.ruby.repository.TodoRepository;

@Service
public class TodoService {

	private final TodoRepository todoRepository;

	public TodoService(TodoRepository todoRepository) {
		this.todoRepository = todoRepository;
	}

	public List<Todo> getAllTodos() {
		return todoRepository.findAll();
	}

	public Todo createTodo(CreateTodoRequest request) {
		Todo todo = new Todo();
		todo.setTitle(request.title().trim());
		todo.setDescription(cleanDescription(request.description()));
		todo.setCompleted(false);
		return todoRepository.save(todo);
	}

	public Todo updateTodo(Long id, UpdateTodoRequest request) {
		Todo todo = getTodoById(id);
		todo.setTitle(request.title().trim());
		todo.setDescription(cleanDescription(request.description()));
		todo.setCompleted(request.completed());
		return todoRepository.save(todo);
	}

	public Todo toggleTodo(Long id) {
		Todo todo = getTodoById(id);
		todo.setCompleted(!todo.isCompleted());
		return todoRepository.save(todo);
	}

	public void deleteTodo(Long id) {
		Todo todo = getTodoById(id);
		todoRepository.delete(todo);
	}

	private Todo getTodoById(Long id) {
		return todoRepository.findById(id)
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Todo not found"));
	}

	private String cleanDescription(String description) {
		if (description == null) {
			return "";
		}

		return description.trim();
	}
}
