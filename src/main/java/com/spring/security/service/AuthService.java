package com.spring.security.service;

import com.spring.security.dto.AuthResponseDto;
import com.spring.security.dto.LoginRequestDto;
import com.spring.security.dto.SignUpRequestDto;
import com.spring.security.dto.UserResponseDto;
import com.spring.security.exception.InvalidCredentialsException;
import com.spring.security.exception.UserExistsException;
import com.spring.security.exception.UserNotFoundException;

public interface AuthService {
    AuthResponseDto login(LoginRequestDto loginRequestDto) throws UserNotFoundException, InvalidCredentialsException;
    UserResponseDto signup(SignUpRequestDto signupRequestDto) throws UserExistsException;
}
