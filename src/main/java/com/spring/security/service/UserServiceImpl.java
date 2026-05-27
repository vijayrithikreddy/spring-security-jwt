package com.spring.security.service;

import com.spring.security.dto.UserResponseDto;
import com.spring.security.entity.User;
import com.spring.security.exception.UserExistsException;
import com.spring.security.exception.UserNotFoundException;
import com.spring.security.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService{
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    @Override
    public UserResponseDto save(User user) throws UserExistsException {
        if (existsByEmail(user.getEmail()))
            throw new UserExistsException("User already Exists exception");
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        User savedUser = userRepository.save(user);
        return modelMapper.map(savedUser,UserResponseDto.class);
    }
    @Override
    public boolean existsByEmail(String email) {
        return userRepository.findByEmail(email).isPresent();
    }

    @Override
    public User findByEmail(String email) throws UserNotFoundException {
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User not found with email : " + email));
    }
}
