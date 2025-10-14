package com.login.auth.entity;

import java.util.Collection;
import java.util.Collections;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import com.login.auth.utils.AuthProvider;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Represents a user in the system with both local and OAuth2 authentication
 * support.
 */
@Entity
@Table(name = "user_table")
public class User implements UserDetails {

	@Id
	private String userId;
	private String name;
	private String email;
	private String password;
	private String about;

	// OAuth2 fields
	@Enumerated(EnumType.STRING)
	private AuthProvider authProvider = AuthProvider.LOCAL; // default provider is LOCAL
	private String providerId; // external provider user ID
	
	// --- MFA fields ---
    private Boolean mfaEnabled = false;
    private String mfaSecret;


	public User() {
	}



	public User(String userId, String name, String email, String password, String about, AuthProvider authProvider,
			String providerId, Boolean mfaEnabled, String mfaSecret) {
		super();
		this.userId = userId;
		this.name = name;
		this.email = email;
		this.password = password;
		this.about = about;
		this.authProvider = authProvider;
		this.providerId = providerId;
		this.mfaEnabled = mfaEnabled;
		this.mfaSecret = mfaSecret;
	}





	// Getters and Setters
	public String getUserId() {
		return userId;
	}

	public void setUserId(String userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	@Override
	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getAbout() {
		return about;
	}

	public void setAbout(String about) {
		this.about = about;
	}

	public AuthProvider getAuthProvider() {
		return authProvider;
	}

	public void setAuthProvider(AuthProvider authProvider) {
		this.authProvider = authProvider;
	}

	public String getProviderId() {
		return providerId;
	}

	public void setProviderId(String providerId) {
		this.providerId = providerId;
	}

	// UserDetails interface implementation
	@Override
	public Collection<? extends GrantedAuthority> getAuthorities() {
		return Collections.singletonList(new SimpleGrantedAuthority("ROLE_USER"));
	}

	@Override
	public String getUsername() {
		return this.email;
	}

	@Override
	public boolean isAccountNonExpired() {
		return true;
	}

	@Override
	public boolean isAccountNonLocked() {
		return true;
	}

	@Override
	public boolean isCredentialsNonExpired() {
		return true;
	}

	@Override
	public boolean isEnabled() {
		return true;
	}



	public Boolean getMfaEnabled() {
		return mfaEnabled;
	}



	public void setMfaEnabled(Boolean mfaEnabled) {
		this.mfaEnabled = mfaEnabled;
	}



	public String getMfaSecret() {
		return mfaSecret;
	}



	public void setMfaSecret(String mfaSecret) {
		this.mfaSecret = mfaSecret;
	}
	
	
}
