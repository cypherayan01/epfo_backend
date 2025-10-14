package com.login.auth.entity;

public class VerifyMfaRequest {
	private String email;
	private String tempToken; // token returned by /auth/login when mfa is required
	private int code; // TOTP code from app

	public VerifyMfaRequest() {
		super();
		// TODO Auto-generated constructor stub
	}

	public VerifyMfaRequest(String email, String tempToken, int code) {
		super();
		this.email = email;
		this.tempToken = tempToken;
		this.code = code;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getTempToken() {
		return tempToken;
	}

	public void setTempToken(String tempToken) {
		this.tempToken = tempToken;
	}

	public int getCode() {
		return code;
	}

	public void setCode(int code) {
		this.code = code;
	}

}
