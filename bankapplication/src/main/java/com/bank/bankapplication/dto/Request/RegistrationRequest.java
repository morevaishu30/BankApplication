package com.bank.bankapplication.dto.Request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RegistrationRequest {

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    @NotBlank(message = "Email is required")
    @Email(message = "Invalid email format")
    private String email;

    @NotBlank(message = "Mobile number is required")
    @Size(min = 10, max = 10, message = "Mobile number must contain 10 digits")
    private String mobileNumber;

    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must contain at least 8 characters")
    private String password;

    public RegistrationRequest() {
    }

    public RegistrationRequest(String firstName, String lastName, String email, String mobileNumber, String password) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.mobileNumber = mobileNumber;
        this.password = password;
    }

    public static RegistrationRequestBuilder builder() {
        return new RegistrationRequestBuilder();
    }

    public static class RegistrationRequestBuilder {
        private String firstName;
        private String lastName;
        private String email;
        private String mobileNumber;
        private String password;

        public RegistrationRequestBuilder firstName(String firstName) { this.firstName = firstName; return this; }
        public RegistrationRequestBuilder lastName(String lastName) { this.lastName = lastName; return this; }
        public RegistrationRequestBuilder email(String email) { this.email = email; return this; }
        public RegistrationRequestBuilder mobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; return this; }
        public RegistrationRequestBuilder password(String password) { this.password = password; return this; }

        public RegistrationRequest build() {
            return new RegistrationRequest(firstName, lastName, email, mobileNumber, password);
        }
    }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getMobileNumber() { return mobileNumber; }
    public void setMobileNumber(String mobileNumber) { this.mobileNumber = mobileNumber; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
}