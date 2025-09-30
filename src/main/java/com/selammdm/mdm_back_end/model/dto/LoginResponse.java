package com.selammdm.mdm_back_end.model.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class LoginResponse {

    private final String token;
    private final UserDto user;
}
