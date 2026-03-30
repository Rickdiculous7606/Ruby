package com.ruby.ruby.service;

import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.ruby.ruby.dto.LoginRequest;
import com.ruby.ruby.dto.LoginResponse;
import com.ruby.ruby.dto.RegisterRequest;
import com.ruby.ruby.dto.RegisterResponse;
import com.ruby.ruby.model.AppUser;
import com.ruby.ruby.repository.AppUserRepository;

@Service
public class AuthService {

	private final AppUserRepository appUserRepository;
	private final PasswordEncoder passwordEncoder;

	public AuthService(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
		this.appUserRepository = appUserRepository;
		this.passwordEncoder = passwordEncoder;
	}

	public LoginResponse login(LoginRequest request) {
		AppUser user = appUserRepository.findByEmailIgnoreCase(request.email().trim())
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password"));

		if (!passwordEncoder.matches(request.password(), user.getPasswordHash())) {
			throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Invalid email or password");
		}

		return new LoginResponse(
			user.getName(),
			user.getEmail(),
			"Login successful"
		);
	}

	public RegisterResponse register(RegisterRequest request) {
		String normalizedEmail = request.email().trim().toLowerCase();

		if (appUserRepository.findByEmailIgnoreCase(normalizedEmail).isPresent()) {
			throw new ResponseStatusException(HttpStatus.CONFLICT, "An account with this email already exists");
		}

		AppUser user = new AppUser();
		user.setName(request.name().trim());
		user.setEmail(normalizedEmail);
		user.setPasswordHash(passwordEncoder.encode(request.password()));
		appUserRepository.save(user);

		return new RegisterResponse(
			user.getName(),
			user.getEmail(),
			"Registration successful"
		);
	}
}
