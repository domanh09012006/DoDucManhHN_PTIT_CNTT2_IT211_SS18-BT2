package com.attraction.session18_bai02.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class RegisterRequest {

    @NotBlank(message = "Username không được để trống")
    private String username;

    @NotBlank(message = "Password không được để trống")
    private String password;

    @NotBlank(message = "Email không được để trống")
    @Email(message = "Email không hợp lệ")
    private String email;
    @Pattern(regexp = "ADMIN|STAFF|CUSTOMER", message = "Role phải là ADMIN, STAFF, hoặc CUSTOMER")
    private String role = "CUSTOMER";
}