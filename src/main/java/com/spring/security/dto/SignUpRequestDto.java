package com.spring.security.dto;

import com.spring.security.enums.Role;
import lombok.Data;
import org.antlr.v4.runtime.misc.NotNull;

@Data
public class SignUpRequestDto {
    
    String name;
    String email;
    String password;
    Role role;
}
