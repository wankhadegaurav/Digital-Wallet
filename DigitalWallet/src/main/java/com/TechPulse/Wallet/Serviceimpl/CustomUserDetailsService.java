package com.TechPulse.Wallet.Serviceimpl;

import java.util.Collection;
import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.TechPulse.Wallet.Model.User;
import com.TechPulse.Wallet.Repository.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService
{
    @Autowired
    private UserRepository userrepository;

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException 
    {
        User  user =userrepository.findByEmail(email)
        .orElseThrow(()-> new UsernameNotFoundException("User Not Found"));

        return new org.springframework.security.core.userdetails.User(
            user.getEmail(),
            user.getPassword(),
            Collections.singleton(
                new SimpleGrantedAuthority("ROLE_"+user.getRole().name())
            )
        );
    }
    
}
