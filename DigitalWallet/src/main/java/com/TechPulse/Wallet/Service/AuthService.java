package com.TechPulse.Wallet.Service;

import com.TechPulse.Wallet.DTO.auth.AdminRegisterRequestDTO;
import com.TechPulse.Wallet.DTO.auth.LoginRequestDTO;
import com.TechPulse.Wallet.DTO.auth.RegisterRequestDTO;
import com.TechPulse.Wallet.Exception.UserAlreadyExistsException;

public interface  AuthService 
{
    void regsiterUser(RegisterRequestDTO dto)throws UserAlreadyExistsException;
    String login(LoginRequestDTO dto); 
    void registerAdmin(AdminRegisterRequestDTO dto)throws UserAlreadyExistsException;
}
