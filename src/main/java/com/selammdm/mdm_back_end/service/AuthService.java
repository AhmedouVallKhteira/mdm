package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.LoginRequest;
import com.selammdm.mdm_back_end.model.dto.LoginResponse;
import com.selammdm.mdm_back_end.model.dto.UserDto;
import com.selammdm.mdm_back_end.model.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserService userService;

    public LoginResponse login(LoginRequest request) {
        User user = userService.findByUsername(request.getUsername())
                .orElseThrow(() -> new IllegalArgumentException("Invalid credentials"));
        if (!user.getPassword().equals(request.getPassword())) {
            throw new IllegalArgumentException("Invalid credentials");
        }
        UserDto dto = UserDto.builder()
                .id(user.getId())
                .username(user.getUsername())
                .email(user.getEmail())
                .roleId(user.getRole() != null ? user.getRole().getId() : null)
                .customerId(user.getCustomer() != null ? user.getCustomer().getId() : null)
                .build();
        return LoginResponse.builder()
                .token(UUID.randomUUID().toString())
                .user(dto)
                .build();
    }
}
