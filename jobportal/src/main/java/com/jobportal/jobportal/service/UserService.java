package com.jobportal.jobportal.service;

import com.jobportal.jobportal.Dto.LoginDto;
import com.jobportal.jobportal.Dto.UserRegistrationDto;
import com.jobportal.jobportal.Repository.UserRepository;
import com.jobportal.jobportal.entities.User;
import com.jobportal.jobportal.enums.Role;
import com.jobportal.jobportal.exception.EmailAlreadyExistedException;
import com.jobportal.jobportal.exception.InvalidCredentialsException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class UserService {

    private UserRepository userRepository;

    private PasswordEncoder passwordEncoder;

    @Autowired
    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public String registerUser(UserRegistrationDto dto) throws EmailAlreadyExistedException {
        if(userRepository.existsByEmail(dto.getEmail())) {
            throw new EmailAlreadyExistedException("Email Already Existed");
        }

        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setPassword(passwordEncoder.encode(dto.getPassword()));
        user.setRole(Role.RECRUITER);

        userRepository.save(user);

        return "User registered successfully";
    }

    public String loginUser(LoginDto dto) throws InvalidCredentialsException {
        User user=userRepository.findByEmail(dto.getEmail()).orElseThrow(()
                -> new InvalidCredentialsException("invalid email or password"));

        if(!passwordEncoder.matches(dto.getPassword(), user.getPassword()))
        {
            throw new InvalidCredentialsException("invalid password");
        }

        return "Logged in successfully";
    }

}
