package com.login.auth.entity;

public class MfaEnableResponse {
    private String secret;
    private String otpAuthUrl;
    private String qrCodeDataUri; // optional - base64 png
	public MfaEnableResponse() {
		super();
		// TODO Auto-generated constructor stub
	}
	public MfaEnableResponse(String secret, String otpAuthUrl, String qrCodeDataUri) {
		super();
		this.secret = secret;
		this.otpAuthUrl = otpAuthUrl;
		this.qrCodeDataUri = qrCodeDataUri;
	}
	public String getSecret() {
		return secret;
	}
	public void setSecret(String secret) {
		this.secret = secret;
	}
	public String getOtpAuthUrl() {
		return otpAuthUrl;
	}
	public void setOtpAuthUrl(String otpAuthUrl) {
		this.otpAuthUrl = otpAuthUrl;
	}
	public String getQrCodeDataUri() {
		return qrCodeDataUri;
	}
	public void setQrCodeDataUri(String qrCodeDataUri) {
		this.qrCodeDataUri = qrCodeDataUri;
	}

    
}
