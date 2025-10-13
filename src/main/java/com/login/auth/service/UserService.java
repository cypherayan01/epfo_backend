package com.login.auth.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.login.auth.entity.User;
import com.login.auth.repository.UserRepository;
import com.login.auth.utils.AuthProvider;

@Service
public class UserService {

	@Autowired
	private UserRepository userRepository;

	@Autowired
	private PasswordEncoder passwordEncoder;

	public List<User> getUsers() {
		return userRepository.findAll();
	}

	public User createUser(User user) {
		user.setUserId(UUID.randomUUID().toString()); // Generate a random unique ID
		user.setPassword(passwordEncoder.encode(user.getPassword()));
		return userRepository.save(user); // Save user to DB
	}

	public Optional<User> findByEmail(String email) {
		return userRepository.findByEmail(email);
	}

	public User updateUser(User user) {
		return userRepository.save(user);
	}

	public User createOrUpdateOAuthUser(String email, String name, AuthProvider provider, String providerId) {
		Optional<User> optional = userRepository.findByEmail(email);
		if (optional.isPresent()) {
			User user = optional.get();
			user.setName(name != null ? name : user.getName());
			user.setAuthProvider(provider);
			user.setProviderId(providerId != null ? providerId : user.getProviderId());
			return userRepository.save(user);
		} else {
			User user = new User();
			user.setUserId(UUID.randomUUID().toString());
			user.setEmail(email);
			user.setName(name != null ? name : email);
			user.setAbout("");
			user.setPassword(passwordEncoder.encode(UUID.randomUUID().toString()));
			user.setAuthProvider(provider);
			user.setProviderId(providerId);
			return userRepository.save(user);
		}
	}
}
