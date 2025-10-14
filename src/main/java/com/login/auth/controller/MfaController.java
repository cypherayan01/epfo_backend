package com.login.auth.controller;

import java.security.Principal;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.login.auth.entity.MfaEnableResponse;
import com.login.auth.entity.User;
import com.login.auth.entity.VerifyMfaRequest;
import com.login.auth.service.MfaService;
import com.login.auth.service.UserService;
import com.warrenstrange.googleauth.GoogleAuthenticatorKey;

@RestController
@RequestMapping("/auth/mfa")
public class MfaController {

	@Autowired
	private MfaService mfaService;

	@Autowired
	private UserService userService;

	// returns { secret, otpAuthUrl, qrCodeDataUri } - user must be authenticated
	// (Principal)
	@PostMapping("/enable/init")
	public ResponseEntity<MfaEnableResponse> initEnableMfa(Principal principal) {
		if (principal == null || principal.getName() == null) {
			return ResponseEntity.status(401).build();
		}
		String email = principal.getName();
		Optional<User> optionalUser = userService.findByEmail(email);
		if (optionalUser.isEmpty()) {
			return ResponseEntity.status(404).build();
		}

		User user = optionalUser.get();
		GoogleAuthenticatorKey key = mfaService.generateSecret();
		String secret = key.getKey();
		String issuer = "YourAppName"; // change to your app name
		String otpAuthUrl = mfaService.getOtpAuthURL(issuer, email, secret);
		String qrDataUri = mfaService.generateQrCodeImageDataUri(otpAuthUrl, 250, 250);

		// store secret temporarily on user but do not enable until user verifies code
		user.setMfaSecret(secret);
		userService.updateUser(user);

		MfaEnableResponse resp = new MfaEnableResponse();
		resp.setSecret(secret);
		resp.setOtpAuthUrl(otpAuthUrl);
		resp.setQrCodeDataUri(qrDataUri);
		return ResponseEntity.ok(resp);
	}

	// verify the code and enable MFA permanently
	@PostMapping("/enable/confirm")
	public ResponseEntity<?> confirmEnableMfa(@RequestBody VerifyMfaRequest req, Principal principal) {
		if (principal == null || principal.getName() == null) {
			return ResponseEntity.status(401).build();
		}
		String email = principal.getName();
		if (!email.equalsIgnoreCase(req.getEmail())) {
			return ResponseEntity.status(403).body("Email mismatch");
		}
		Optional<User> optionalUser = userService.findByEmail(email);
		if (optionalUser.isEmpty()) {
			return ResponseEntity.status(404).build();
		}
		User user = optionalUser.get();
		String secret = user.getMfaSecret();
		if (secret == null) {
			return ResponseEntity.badRequest().body("MFA init not done");
		}
		boolean ok = mfaService.verifyCode(secret, req.getCode());
		if (!ok) {
			return ResponseEntity.status(400).body("Invalid code");
		}
		user.setMfaEnabled(true);
		userService.updateUser(user);
		return ResponseEntity.ok(Map.of("message", "MFA enabled"));
	}

	// disable MFA - authenticated user provides current password or TOTP for
	// safety; here using TOTP
	@PostMapping("/disable")
	public ResponseEntity<?> disableMfa(@RequestBody VerifyMfaRequest req, Principal principal) {
		if (principal == null || principal.getName() == null) {
			return ResponseEntity.status(401).build();
		}
		String email = principal.getName();
		if (!email.equalsIgnoreCase(req.getEmail())) {
			return ResponseEntity.status(403).body("Email mismatch");
		}
		Optional<User> optionalUser = userService.findByEmail(email);
		if (optionalUser.isEmpty()) {
			return ResponseEntity.status(404).build();
		}
		User user = optionalUser.get();
		String secret = user.getMfaSecret();
		if (secret == null) {
			return ResponseEntity.badRequest().body("MFA not configured");
		}
		boolean ok = mfaService.verifyCode(secret, req.getCode());
		if (!ok) {
			return ResponseEntity.status(400).body("Invalid code");
		}
		user.setMfaEnabled(false);
		user.setMfaSecret(null);
		userService.updateUser(user);
		// clear tokens
		// optional: delete temp tokens for this email
		return ResponseEntity.ok(Map.of("message", "MFA disabled"));
	}
}
