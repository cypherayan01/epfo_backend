package com.login.auth.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.login.auth.entity.MfaTempToken;

public interface MfaTempTokenRepository extends JpaRepository<MfaTempToken, Long> {
	Optional<MfaTempToken> findByToken(String token);

	void deleteByToken(String token);

	void deleteByEmail(String email);
}
