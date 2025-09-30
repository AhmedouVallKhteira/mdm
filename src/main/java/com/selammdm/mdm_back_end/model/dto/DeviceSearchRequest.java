package com.selammdm.mdm_back_end.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DeviceSearchRequest {

    private String query;
    private Long groupId;
    private Long configurationId;
    private int page = 0;
    private int size = 20;
}
