package com.selammdm.mdm_back_end.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class DeviceDto {

    private Long id;
    private String number;
    private String name;
    private String status;
    private Long configurationId;
    private Long groupId;
    private Long customerId;
}
