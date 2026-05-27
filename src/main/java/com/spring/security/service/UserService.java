package com.spring.security.service;

import com.spring.security.dto.UserResponseDto;
import com.spring.security.entity.User;
import com.spring.security.exception.UserExistsException;
import com.spring.security.exception.UserNotFoundException;

public interface UserService {
    UserResponseDto save(User user) throws UserExistsException;
    User findByEmail(String email) throws UserNotFoundException;
    boolean existsByEmail(String email);
}
