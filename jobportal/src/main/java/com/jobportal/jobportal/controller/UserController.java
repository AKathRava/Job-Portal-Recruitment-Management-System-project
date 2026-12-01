package com.jobportal.jobportal.controller;


import com.jobportal.jobportal.Dto.ApiResponse;
import com.jobportal.jobportal.Dto.LoginDto;
import com.jobportal.jobportal.Dto.UserRegistrationDto;
import com.jobportal.jobportal.entities.User;
import com.jobportal.jobportal.exception.EmailAlreadyExistedException;
import com.jobportal.jobportal.exception.InvalidCredentialsException;
import com.jobportal.jobportal.service.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/users") //common url for all
public class UserController {

    private UserService userService;

    @Autowired
    public UserController(UserService userService)
    {
        this.userService = userService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@Valid @RequestBody UserRegistrationDto dto) throws EmailAlreadyExistedException {
        String result = userService.registerUser(dto);

        ApiResponse<Void>  response = new ApiResponse<>
                (
                        "User registered Successfully",
                        true,
                        null
                );

        return ResponseEntity.status(HttpStatus.OK).body(result);
    }

    @PostMapping("/login")
    public ResponseEntity<String> loginUser(@Valid @RequestBody LoginDto dto) throws InvalidCredentialsException
    {
        String result = userService.loginUser(dto);

        ApiResponse<Void> response = new ApiResponse<>
                (
                       result,
                       true,
                       null
                );
        return new ResponseEntity(response, HttpStatus.OK);
    }

}

