package com.ruby.ruby.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ruby.ruby.model.AppUser;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {

	Optional<AppUser> findByEmailIgnoreCase(String email);
}
