package com.spring.security.dto;

import com.spring.security.enums.Role;
import lombok.Data;

@Data
public class UserResponseDto {
    Integer id;

    String name;

    String email;

    Role role;
}
