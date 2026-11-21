package com.bank.bankapplication.dto.Request;

public class LoginResponse {
    private String message;
    private Long userId;
    private String email;
    private String role;
    private String token;

    public LoginResponse() {
    }

    public LoginResponse(String message, Long userId, String email, String role, String token) {
        this.message = message;
        this.userId = userId;
        this.email = email;
        this.role = role;
        this.token = token;
    }

    public static LoginResponseBuilder builder() {
        return new LoginResponseBuilder();
    }

    public static class LoginResponseBuilder {
        private String message;
        private Long userId;
        private String email;
        private String role;
        private String token;

        public LoginResponseBuilder message(String message) { this.message = message; return this; }
        public LoginResponseBuilder userId(Long userId) { this.userId = userId; return this; }
        public LoginResponseBuilder email(String email) { this.email = email; return this; }
        public LoginResponseBuilder role(String role) { this.role = role; return this; }
        public LoginResponseBuilder token(String token) { this.token = token; return this; }

        public LoginResponse build() {
            return new LoginResponse(message, userId, email, role, token);
        }
    }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
    public Long getUserId() { return userId; }
    public void setUserId(Long userId) { this.userId = userId; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getRole() { return role; }
    public void setRole(String role) { this.role = role; }
    public String getToken() { return token; }
    public void setToken(String token) { this.token = token; }
}
