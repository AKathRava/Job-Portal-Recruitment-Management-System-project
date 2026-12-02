package com.jobportal.jobportal.service;

import com.jobportal.jobportal.Repository.UserRepository;
import com.jobportal.jobportal.entities.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CustomUserDetailsService implements UserDetailsService
{

    UserRepository userRepository;

    @Autowired
    public CustomUserDetailsService(UserRepository userRepository)
    {
        this.userRepository = userRepository;
    }


    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user =userRepository
                .findByEmail(email)
                .orElseThrow(()->new UsernameNotFoundException("User not found with username: " + email));

        return org.springframework
                .security
                .core
                .userdetails
                .User.withUsername(user.getEmail())
                .password(user.getPassword())
                .roles(user.getRole().name()) //converts to string
                .build();
    }
}
