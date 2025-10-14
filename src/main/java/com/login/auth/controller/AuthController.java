package com.login.auth.controller;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.Principal;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import com.google.api.client.googleapis.auth.oauth2.GoogleIdTokenVerifier;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.api.client.json.jackson2.JacksonFactory;
import com.login.auth.entity.ForgetPasswordRequest;
import com.login.auth.entity.JwtRequest;
import com.login.auth.entity.JwtResponse;
import com.login.auth.entity.LoginResponseExtended;
import com.login.auth.entity.User;
import com.login.auth.entity.VerifyMfaRequest;
import com.login.auth.security.JwtHelper;
import com.login.auth.service.EmailService;
import com.login.auth.service.MfaService;
import com.login.auth.service.OtpService;
import com.login.auth.service.UserService;
import com.login.auth.utils.AuthProvider;

@RestController
@RequestMapping("/auth")
public class AuthController {

	@Autowired
	private UserDetailsService userDetailsService;

	@Autowired
	private AuthenticationManager manager;

	@Autowired
	private PasswordEncoder passwordEncoder;

	@Autowired
	private JwtHelper helper;

	@Autowired
	private UserService userService;

	@Autowired
	private OtpService otpService;

	@Autowired
	private EmailService emailService;
	
	@Autowired
	private MfaService mfaService;

	private Logger logger = LoggerFactory.getLogger(AuthController.class);

	String CLIENT_ID = "81327064303-09319gg2usdfb6lhsi51s6pnma6ruj1d.apps.googleusercontent.com";

	@PostMapping("/login")
	public ResponseEntity<?> login(@RequestBody JwtRequest request) {
	    this.doAuthenticate(request.getEmail(), request.getPassword());
	    User user = (User) userDetailsService.loadUserByUsername(request.getEmail());

	    if (user.getMfaEnabled() != null && user.getMfaEnabled()) {
	        // user has MFA enabled -> create and return a temporary token and mfaRequired flag
	        String tempToken = mfaService.generateTempToken(user.getEmail(), 5); // 5 minutes validity
	        LoginResponseExtended resp = new LoginResponseExtended();
	        resp.setMfaRequired(true);
	        resp.setTempToken(tempToken);
	        resp.setMessage("MFA required");
	        return ResponseEntity.status(HttpStatus.OK).body(resp);
	    } else {
	        // normal behavior - non-MFA user (unchanged)
	        UserDetails userDetails = userDetailsService.loadUserByUsername(request.getEmail());
	        String token = this.helper.generateToken(userDetails);
	        JwtResponse response = JwtResponse.builder()
	                .token(token)
	                .mfaEnabled(user.getMfaEnabled()) // will be false here
	                .build();
	        return new ResponseEntity<>(response, HttpStatus.OK);
	    }
	}


	private void doAuthenticate(String email, String password) {
		UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(email, password);
		try {
			manager.authenticate(authentication);
		} catch (BadCredentialsException e) {
			throw new BadCredentialsException(" Invalid Username or Password !!");
		}
	}

	@ExceptionHandler(BadCredentialsException.class)
	public String exceptionHandler() {
		return "Credentials Invalid !!";
	}

	@PostMapping("/create-user")
	public User createUser(@RequestBody User user) {
		return userService.createUser(user);
	}

	@GetMapping("/current-user")
	public User getCurrentUser(Principal principal) {
		return ((User) this.userDetailsService.loadUserByUsername(principal.getName()));
	}

	@PostMapping("/forget-password/request-otp")
	public ResponseEntity<Map<String, String>> requestOtp(@RequestBody Map<String, String> request) {
		Map<String, String> response = new HashMap<>();
		String email = request.get("email");
		Optional<User> optionalUser = userService.findByEmail(email);
		if (optionalUser.isEmpty()) {
			response.put("message", "Email not found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		}
		String otp = otpService.generateOtp(email);
		emailService.sendOtpEmail(email, otp);
		response.put("message", "OTP sent to your email");
		return ResponseEntity.ok(response);
	}

	@PostMapping("/forget-password/verify-otp")
	public ResponseEntity<Map<String, String>> verifyOtpAndResetPassword(@RequestBody ForgetPasswordRequest request) {
		Map<String, String> response = new HashMap<>();
		Optional<User> optionalUser = userService.findByEmail(request.getEmail());
		if (optionalUser.isEmpty()) {
			response.put("message", "User not found");
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
		}
		if (!otpService.verifyOtp(request.getEmail(), request.getOtp())) {
			response.put("message", "Invalid or expired OTP");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		}
		if (!request.getNewPassword().equals(request.getConfirmPassword())) {
			response.put("message", "Passwords do not match");
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
		}
		User user = optionalUser.get();
		user.setPassword(passwordEncoder.encode(request.getNewPassword()));
		userService.updateUser(user);
		otpService.clearOtp(request.getEmail());
		response.put("message", "Password updated successfully");
		return ResponseEntity.ok(response);
	}

	@PostMapping("/google-login")
	public ResponseEntity<JwtResponse> loginWithGoogle(@RequestBody Map<String, String> body)
			throws GeneralSecurityException, IOException {
		String idTokenString = body.get("idToken");
		if (idTokenString == null || idTokenString.isEmpty()) {
			return ResponseEntity.badRequest().build();
		}
		try {
			SSLContext sslContext = SSLContext.getInstance("TLS");
			sslContext.init(null, new TrustManager[] { new X509TrustManager() {
				public void checkClientTrusted(X509Certificate[] chain, String authType) {
				}

				public void checkServerTrusted(X509Certificate[] chain, String authType) {
				}

				public X509Certificate[] getAcceptedIssuers() {
					return new X509Certificate[0];
				}
			} }, new java.security.SecureRandom());

			NetHttpTransport transport = new NetHttpTransport.Builder()
					.setSslSocketFactory(sslContext.getSocketFactory()).build();

			GoogleIdTokenVerifier verifier = new GoogleIdTokenVerifier.Builder(transport, new JacksonFactory())
					.setAudience(Collections.singletonList(CLIENT_ID)).build();

			GoogleIdToken idToken = verifier.verify(idTokenString);
			if (idToken == null) {
				return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(null);
			}

			GoogleIdToken.Payload payload = idToken.getPayload();
			String email = payload.getEmail();
			String name = (String) payload.get("name");
			String providerId = payload.getSubject();

			User user = userService.createOrUpdateOAuthUser(email, name, AuthProvider.GOOGLE, providerId);

			UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
			String token = helper.generateToken(userDetails);

			return ResponseEntity.ok(JwtResponse.builder().token(token).build());
		} catch (Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	
	@PostMapping("/verify-mfa")
	public ResponseEntity<JwtResponse> verifyMfa(@RequestBody VerifyMfaRequest request) {
	    // validate temp token and then the TOTP code
	    Optional<User> optUser = userService.findByEmail(request.getEmail());
	    if (optUser.isEmpty()) {
	        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
	    }
	    User user = optUser.get();

	    boolean tokenValid = mfaService.validateAndConsumeTempToken(request.getTempToken(), request.getEmail());
	    if (!tokenValid) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	    }

	    boolean ok = mfaService.verifyCode(user.getMfaSecret(), request.getCode());
	    if (!ok) {
	        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
	    }

	    UserDetails userDetails = userDetailsService.loadUserByUsername(user.getEmail());
	    String token = helper.generateToken(userDetails);
	    return ResponseEntity.ok(JwtResponse.builder().token(token).mfaEnabled(true).build());
	}

	
}
