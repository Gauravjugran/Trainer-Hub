package com.examly.springapp.model;

import jakarta.validation.constraints.NotBlank;

import lombok.Data;

@Data
public class UserDTO {
    private long userId;
    @NotBlank(message = "Email is mandatory")
    private String email;

    @NotBlank(message = "Password is mandatory")
    private String password;

    @NotBlank(message = "Username is mandatory")
    private String username;

    @NotBlank(message = "Mobile number is mandatory")
    private String mobileNumber;

    @NotBlank(message = "User role is mandatory")
    private String userRole;
}
