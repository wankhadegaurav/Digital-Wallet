package com.TechPulse.Wallet.Serviceimpl;

import com.TechPulse.Wallet.Utility.JwtService;
import java.math.BigDecimal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import com.TechPulse.Wallet.DTO.auth.AdminRegisterRequestDTO;
import com.TechPulse.Wallet.DTO.auth.LoginRequestDTO;
import com.TechPulse.Wallet.DTO.auth.RegisterRequestDTO;
import com.TechPulse.Wallet.Exception.UserAlreadyExistsException;
import com.TechPulse.Wallet.Model.Role;
import com.TechPulse.Wallet.Model.User;
import com.TechPulse.Wallet.Model.Wallet;
import com.TechPulse.Wallet.Repository.UserRepository;
import com.TechPulse.Wallet.Repository.WalletRepository;
import com.TechPulse.Wallet.Service.AuthService;

import jakarta.transaction.Transactional;
import jakarta.validation.Valid;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.*;

@Service
public class AuthServiceimp implements AuthService
{

    @Autowired
   private JwtService jwtService; 

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private WalletRepository walletRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private AuthenticationManager authenticationManager;

   
    @Override
    @Transactional
    public void regsiterUser( @Valid RegisterRequestDTO dto) throws UserAlreadyExistsException 
    {
       if(userRepository.findByEmail(dto.getEmail()).isPresent()){
        throw new UserAlreadyExistsException("User Already exits");
       }

       User user = new User();
       user.setEmail(dto.getEmail());
       user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.USER);
     
       User savedUser=userRepository.save(user);
       Wallet wallet = new Wallet();
       wallet.setUser(savedUser);
       wallet.setBalance(BigDecimal.ZERO);

       walletRepository.save(wallet);
    
    }

    @Override
    public String login(LoginRequestDTO dto) 
    {
       try {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        dto.getEmail(),
                        dto.getPassword()
                )
        );

        if (authentication.isAuthenticated()) {
            return jwtService.generateToken(dto.getEmail());
        }

        return "Authentication Failed";

    } catch (Exception e) {
        return "Invalid Email or Password";
    }

    }

    @Override
    @Transactional
    public void registerAdmin(AdminRegisterRequestDTO dto) throws UserAlreadyExistsException 
    {
        if(userRepository.findByEmail(dto.getEmail()).isPresent()){
            throw new UserAlreadyExistsException("User Already Exists");
        }
          User user = new User();
            user.setEmail(dto.getEmail());
            user.setPassword(passwordEncoder.encode(dto.getPassword()));
            user.setRole(Role.ADMIN);

          User SavedAdmin = userRepository.save(user);

    }

    

    
}
