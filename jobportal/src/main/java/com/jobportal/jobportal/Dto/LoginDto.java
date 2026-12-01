package com.jobportal.jobportal.Dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LoginDto {

    @NotBlank(message = "email required")
    @Email(message = "Enter valid email")
    private String email;

    @NotBlank(message = "password required")
    @Size(min = 8,max = 12,message = "password should be atleast of 8 characters")
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
