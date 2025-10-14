package com.login.auth.service;

import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.UUID;

import javax.imageio.ImageIO;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.login.auth.entity.MfaTempToken;
import com.login.auth.repository.MfaTempTokenRepository;
import com.warrenstrange.googleauth.GoogleAuthenticator;
import com.warrenstrange.googleauth.GoogleAuthenticatorConfig;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;

@Service
public class MfaService {

	private final GoogleAuthenticator gAuth;

	@Autowired
	private MfaTempTokenRepository tempTokenRepository;

	public MfaService() {
		GoogleAuthenticatorConfig config = new GoogleAuthenticatorConfig.GoogleAuthenticatorConfigBuilder()
				.setTimeStepSizeInMillis(30_000) // 30-second time window
				.setWindowSize(3) // allow ±3 time steps for clock drift
				.build();

		this.gAuth = new GoogleAuthenticator(config);
	}

	/**
	 * Generates a new secret key for a user.
	 */
	public GoogleAuthenticatorKey generateSecret() {
		return gAuth.createCredentials();
	}

	/**
	 * Builds a standard otpauth URL for use with Google Authenticator.
	 */
	public String getOtpAuthURL(String issuer, String accountName, String secret) {
		return String.format("otpauth://totp/%s:%s?secret=%s&issuer=%s", urlEncode(issuer), urlEncode(accountName),
				secret, urlEncode(issuer));
	}

	private String urlEncode(String s) {
		try {
			return java.net.URLEncoder.encode(s, java.nio.charset.StandardCharsets.UTF_8.toString()).replace("+",
					"%20");
		} catch (Exception e) {
			return s;
		}
	}

	/**
	 * Verifies a user-provided TOTP code against the secret.
	 */
	public boolean verifyCode(String secret, int code) {
		return gAuth.authorize(secret, code);
	}

	/**
	 * Generates a short-lived token (e.g., for MFA fallback).
	 */
	public String generateTempToken(String email, int minutesValid) {
		String token = UUID.randomUUID().toString();
		LocalDateTime expiry = LocalDateTime.now().plusMinutes(minutesValid);
		MfaTempToken t = new MfaTempToken(token, email, expiry);
		tempTokenRepository.save(t);
		return token;
	}

	/**
	 * Validates and consumes a temporary MFA token.
	 */
	@Transactional
	public boolean validateAndConsumeTempToken(String token, String email) {
		return tempTokenRepository.findByToken(token)
				.filter(t -> t.getEmail().equalsIgnoreCase(email) && t.getExpiryTime().isAfter(LocalDateTime.now()))
				.map(t -> {
					tempTokenRepository.deleteByToken(token);
					return true;
				}).orElse(false);
	}

	/**
	 * Generates a QR Code Data URI for embedding in an <img> tag.
	 */
	public String generateQrCodeImageDataUri(String otpAuthUrl, int width, int height) {
		try {
			QRCodeWriter qrCodeWriter = new QRCodeWriter();
			BitMatrix bitMatrix = qrCodeWriter.encode(otpAuthUrl, BarcodeFormat.QR_CODE, width, height);
			BufferedImage image = MatrixToImageWriter.toBufferedImage(bitMatrix);
			ByteArrayOutputStream baos = new ByteArrayOutputStream();
			ImageIO.write(image, "png", baos);
			byte[] bytes = baos.toByteArray();
			String base64 = Base64.getEncoder().encodeToString(bytes);
			return "data:image/png;base64," + base64;
		} catch (Exception e) {
			throw new RuntimeException("Failed to generate QR code", e);
		}
	}
}
