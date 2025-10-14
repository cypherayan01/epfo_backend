package com.login.auth.entity;

public class LoginResponseExtended {
	private boolean mfaRequired;
	private String tempToken; // non-null when mfaRequired==true
	private String message;
	private String token; // if mfaRequired==false, token contains the JWT (same as previous
							// JwtResponse.token)

	public LoginResponseExtended() {
		super();
		// TODO Auto-generated constructor stub
	}

	public LoginResponseExtended(boolean mfaRequired, String tempToken, String message, String token) {
		super();
		this.mfaRequired = mfaRequired;
		this.tempToken = tempToken;
		this.message = message;
		this.token = token;
	}

	public boolean isMfaRequired() {
		return mfaRequired;
	}

	public void setMfaRequired(boolean mfaRequired) {
		this.mfaRequired = mfaRequired;
	}

	public String getTempToken() {
		return tempToken;
	}

	public void setTempToken(String tempToken) {
		this.tempToken = tempToken;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

}