package com.login.auth.service;

import java.time.LocalDateTime;
import java.util.Random;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.login.auth.entity.Otp;
import com.login.auth.repository.OtpRepository;

import jakarta.transaction.Transactional;

@Service
public class OtpService {

	@Autowired
	private OtpRepository otpRepository;

	@Transactional
	public String generateOtp(String email) {
		otpRepository.deleteByEmail(email);

		String otp = String.format("%06d", new Random().nextInt(999999));
		Otp otpEntity = new Otp(email, otp, LocalDateTime.now().plusMinutes(10));
		otpRepository.save(otpEntity);

		return otp;
	}

	public boolean verifyOtp(String email, String otp) {
		return otpRepository.findByEmailAndOtp(email, otp).filter(o -> o.getExpiryTime().isAfter(LocalDateTime.now()))
				.isPresent();
	}

	@Transactional
	public void clearOtp(String email) {
		otpRepository.deleteByEmail(email);
	}
}
