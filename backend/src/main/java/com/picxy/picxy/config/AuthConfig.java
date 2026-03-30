package com.ruby.ruby.config;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.ruby.ruby.model.AppUser;
import com.ruby.ruby.repository.AppUserRepository;

@Configuration
public class AuthConfig {

	@Bean
	public PasswordEncoder passwordEncoder() {
		return new BCryptPasswordEncoder();
	}

	@Bean
	public CommandLineRunner seedDemoUser(AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
		return args -> {
			if (appUserRepository.findByEmailIgnoreCase("hello@rubytodo.app").isPresent()) {
				return;
			}

			AppUser user = new AppUser();
			user.setName("Ruby Demo");
			user.setEmail("hello@rubytodo.app");
			user.setPasswordHash(passwordEncoder.encode("ruby123"));
			appUserRepository.save(user);
		};
	}
}
