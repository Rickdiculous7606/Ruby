package com.ruby.ruby.controller;

import java.util.stream.Collectors;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import com.ruby.ruby.dto.ApiMessageResponse;

@RestControllerAdvice
public class ApiExceptionHandler {

	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<ApiMessageResponse> handleValidation(MethodArgumentNotValidException exception) {
		String message = exception.getBindingResult()
			.getFieldErrors()
			.stream()
			.map(FieldError::getDefaultMessage)
			.collect(Collectors.joining(", "));

		if (message.isBlank()) {
			message = "Invalid request";
		}

		return ResponseEntity.badRequest().body(new ApiMessageResponse(message));
	}

	@ExceptionHandler(ResponseStatusException.class)
	public ResponseEntity<ApiMessageResponse> handleResponseStatus(ResponseStatusException exception) {
		HttpStatus status = HttpStatus.valueOf(exception.getStatusCode().value());
		String message = exception.getReason() == null ? "Request failed" : exception.getReason();
		return ResponseEntity.status(status).body(new ApiMessageResponse(message));
	}

	@ExceptionHandler(Exception.class)
	public ResponseEntity<ApiMessageResponse> handleUnexpected(Exception exception) {
		return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
			.body(new ApiMessageResponse("Something went wrong on the server"));
	}
}
