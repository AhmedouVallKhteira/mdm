package com.selammdm.mdm_back_end.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SettingUpdateRequest {

    private String key;
    private String value;
    private String scope;
}
