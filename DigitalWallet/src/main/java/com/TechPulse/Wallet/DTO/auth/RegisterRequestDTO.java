package com.TechPulse.Wallet.DTO.auth;




import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;


@Data
public class RegisterRequestDTO 
{
    @NotBlank
    @Email(regexp = "^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-zA-Z]{2,}$" )
    @NotBlank(message = "Invalid Email")
    private String email;  
    
    @NotBlank
    @Pattern(
      regexp = "^(?=.*[0-9])(?=.*[a-z])(?=.*[A-Z])(?=.*[@#$%^&+=!_]).{8,20}$",
        message = "Password must be 8-20 characters long and include at least one uppercase letter, one lowercase letter, one number, and one special character."
    )
    private String password;

     

    
}
