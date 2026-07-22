package com.TechPulse.Wallet.Service;

import com.TechPulse.Wallet.DTO.auth.RegisterRequestDTO;
import com.TechPulse.Wallet.Exception.UserAlreadyExistsException;

public interface UserService 
{
    String registerUser(RegisterRequestDTO dto) throws UserAlreadyExistsException;
}
