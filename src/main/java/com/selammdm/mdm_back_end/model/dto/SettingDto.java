package com.selammdm.mdm_back_end.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class SettingDto {

    private Long id;
    private String key;
    private String value;
    private String scope;
}
