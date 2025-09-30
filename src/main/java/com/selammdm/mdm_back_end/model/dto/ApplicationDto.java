package com.selammdm.mdm_back_end.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ApplicationDto {

    private Long id;
    private String name;
    private String packageId;
    private String version;
    private Long customerId;
}
