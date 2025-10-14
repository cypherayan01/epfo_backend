package com.login.auth.entity;

public class JwtResponse {

    private String token;
    private boolean mfaEnabled; // new field

    public JwtResponse() {
        super();
    }

    public JwtResponse(String token, boolean mfaEnabled) {
        super();
        this.token = token;
        this.mfaEnabled = mfaEnabled;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }

    public boolean isMfaEnabled() {
        return mfaEnabled;
    }

    public void setMfaEnabled(boolean mfaEnabled) {
        this.mfaEnabled = mfaEnabled;
    }

    @Override
    public String toString() {
        return "JwtResponse [token=" + token + ", mfaEnabled=" + mfaEnabled + "]";
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String token;
        private boolean mfaEnabled;

        public Builder token(String token) {
            this.token = token;
            return this;
        }

        public Builder mfaEnabled(boolean mfaEnabled) {
            this.mfaEnabled = mfaEnabled;
            return this;
        }

        public JwtResponse build() {
            return new JwtResponse(token, mfaEnabled);
        }
    }
}
