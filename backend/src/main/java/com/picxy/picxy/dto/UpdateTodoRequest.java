package com.ruby.ruby.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UpdateTodoRequest(
	@NotBlank(message = "Title is required")
	String title,
	String description,
	@NotNull(message = "Completed flag is required")
	Boolean completed
) {
}
