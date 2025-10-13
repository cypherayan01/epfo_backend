package com.login.auth.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

	@Autowired
	private JavaMailSender mailSender;

	public void sendOtpEmail(String toEmail, String otp) {
		String resetLink = "http://localhost:8081/auth/forget-password/verify-otp";

		SimpleMailMessage message = new SimpleMailMessage();
		message.setTo(toEmail);
		message.setSubject("Your OTP for Password Reset");
		message.setText("Your OTP for password reset is: " + otp + "\nIt will expire in 10 minutes."
				+ "\n\nYou can verify the OTP and reset your password by visiting the following link:\n" + resetLink
				+ "\n\n(Note: This link is for frontend/backend reference. You may need to build a frontend UI to accept OTP and new password.)");
		mailSender.send(message);
	}
}