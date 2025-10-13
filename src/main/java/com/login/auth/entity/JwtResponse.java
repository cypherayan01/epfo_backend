package com.login.auth.entity;

public class JwtResponse {
    
    private String token;

    public JwtResponse() {
        super();
    }

    public JwtResponse(String token) {
        super();
        this.token = token;
    }

    public String getToken() {
        return token;
    }

    public void setToken(String token) {
        this.token = token;
    }
    @Override
    public String toString() {
        return "JwtResponse [token=" + token +"]";
    }
    
    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {
        private String token;

        public Builder token(String token) {
            this.token = token;
            return this;
        }

        public JwtResponse build() {
            return new JwtResponse(token);
        }
    }
}
