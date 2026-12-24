package com.obs.bank.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

public class RegisterRequest {
    @NotBlank @Size(min=3)
    public String name;

    @NotBlank @Email
    public String email;

    @NotBlank @Size(min=6)
    public String password;

    @NotBlank @Pattern(regexp = "^[0-9]{10}$", message = "phone must be 10 digits")
    public String phone;

    public String address;

   
}
