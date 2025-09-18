package com.mayank.UserService.controllers;

import com.mayank.UserService.dtos.LoginRequestDto;
import com.mayank.UserService.dtos.SignUpRequestDto;
import com.mayank.UserService.dtos.SignUpResponseDto;
import com.mayank.UserService.dtos.TokenResponseDto;
import com.mayank.UserService.exceptions.InvalidCredentialException;
import com.mayank.UserService.exceptions.UserAlreadyExistsException;
import com.mayank.UserService.models.Token;
import com.mayank.UserService.models.User;
import com.mayank.UserService.services.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    @PostMapping("/signUp")
    public SignUpResponseDto signUp(@RequestBody SignUpRequestDto requestDto) throws UserAlreadyExistsException {
        User user = userService.addUser(requestDto.getName(),
                requestDto.getEmail(),
                requestDto.getPassword());
        return SignUpResponseDto.from(user);
    }

    @PostMapping("/login")
    public TokenResponseDto login(@RequestBody LoginRequestDto requestDto) throws UserAlreadyExistsException, InvalidCredentialException {
        Token token = userService.login(requestDto.getEmail(),
                requestDto.getPassword());
        return TokenResponseDto.from(token);
    }

    @GetMapping("/validate/{token}")
    public Boolean validateToken(@PathVariable String token){
        return userService.validateToken(token);
    }
}
