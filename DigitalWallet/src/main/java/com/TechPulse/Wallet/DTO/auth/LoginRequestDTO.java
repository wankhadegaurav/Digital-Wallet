package com.TechPulse.Wallet.DTO.auth;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;


@Data
public class LoginRequestDTO 
{
    @Email
    @NotBlank(message = "Invalid Email")
    private String email;   
    
    @NotBlank(message = "password cannot be blank")
    private String password;
}
