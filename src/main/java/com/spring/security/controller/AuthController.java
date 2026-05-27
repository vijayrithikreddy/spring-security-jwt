package com.spring.security.controller;

import com.spring.security.dto.AuthResponseDto;
import com.spring.security.dto.LoginRequestDto;
import com.spring.security.dto.SignUpRequestDto;
import com.spring.security.dto.UserResponseDto;
import com.spring.security.exception.InvalidCredentialsException;
import com.spring.security.exception.UserExistsException;
import com.spring.security.exception.UserNotFoundException;
import com.spring.security.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("api/auth")
public class AuthController {
    private final AuthService authService;

    @PostMapping("/login")
    public ResponseEntity<AuthResponseDto> login(@RequestBody LoginRequestDto loginRequestDto) throws UserNotFoundException, InvalidCredentialsException {

        return ResponseEntity.ok(authService.login(loginRequestDto));
    }

    @PostMapping("/signup")
    public ResponseEntity<UserResponseDto> signup(@RequestBody SignUpRequestDto signupRequestDto) throws UserExistsException {

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(authService.signup(signupRequestDto));
    }

}
