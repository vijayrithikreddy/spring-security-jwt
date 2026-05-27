package com.spring.security.service;

import com.spring.security.dto.AuthResponseDto;
import com.spring.security.dto.LoginRequestDto;
import com.spring.security.dto.SignUpRequestDto;
import com.spring.security.dto.UserResponseDto;
import com.spring.security.entity.User;
import com.spring.security.exception.InvalidCredentialsException;
import com.spring.security.exception.UserExistsException;
import com.spring.security.exception.UserNotFoundException;
import com.spring.security.security.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService{
    private final UserService userService;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;
    @Override
    public UserResponseDto signup(SignUpRequestDto signupRequestDto) throws UserExistsException {
        if(userService.existsByEmail(signupRequestDto.getEmail())) {
            throw new UserExistsException("User already exists with email : " + signupRequestDto.getEmail());
        }
        User user = modelMapper.map(signupRequestDto, User.class);
        return userService.save(user);
    }

    @Override
    public AuthResponseDto login(LoginRequestDto loginRequestDto) throws UserNotFoundException, InvalidCredentialsException {
        User user = userService.findByEmail(loginRequestDto.getEmail());
        boolean isValidPassword = passwordEncoder.matches(loginRequestDto.getPassword(),user.getPassword());

        if(!isValidPassword) {
            throw new InvalidCredentialsException("Invalid email or password");
        }
        String accessToken = jwtUtil.generateAccessToken(user);
        String refreshToken = jwtUtil.generateRefreshToken(user);
        return AuthResponseDto.builder()
                .accessToken(accessToken)
                .refreshToken(refreshToken)
                .user(modelMapper.map(user,UserResponseDto.class))
                .build();
    }

}
