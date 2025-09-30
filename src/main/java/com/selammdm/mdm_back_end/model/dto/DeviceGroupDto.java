package com.selammdm.mdm_back_end.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class DeviceGroupDto {

    private Long id;
    private String name;
    private String description;
}
