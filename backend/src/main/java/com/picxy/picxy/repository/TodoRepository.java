package com.ruby.ruby.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ruby.ruby.model.Todo;

public interface TodoRepository extends JpaRepository<Todo, Long> {
}
