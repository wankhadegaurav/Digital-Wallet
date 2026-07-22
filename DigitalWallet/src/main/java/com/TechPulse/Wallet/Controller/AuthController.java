package com.TechPulse.Wallet.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.TechPulse.Wallet.DTO.auth.AdminRegisterRequestDTO;
import com.TechPulse.Wallet.DTO.auth.LoginRequestDTO;
import com.TechPulse.Wallet.DTO.auth.RegisterRequestDTO;
import com.TechPulse.Wallet.Exception.UserAlreadyExistsException;
import com.TechPulse.Wallet.Service.AuthService;

import jakarta.validation.Valid;


@RestController
@RequestMapping("/auth")
public class AuthController 
{
    @Autowired
    private AuthService authService;
    
    @PostMapping("/register")
    public ResponseEntity<String> RegisterUser(@RequestBody RegisterRequestDTO dto)throws UserAlreadyExistsException
    {
       
        authService.regsiterUser(dto);
        return new ResponseEntity<>("User Registered Successfully",HttpStatus.CREATED);
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@Valid @RequestBody LoginRequestDTO dto)
    {
    
        String token = authService.login(dto);
        return new ResponseEntity<>(token,HttpStatus.OK);
    }
    
    @PostMapping("/register-admin")
    public ResponseEntity<String> registerAdmin(
        @RequestBody AdminRegisterRequestDTO dto
    ) throws UserAlreadyExistsException
    {
        authService.registerAdmin(dto);
        return new ResponseEntity<>("Admin Registered SuccessFully",HttpStatus.CREATED);
    }

}
