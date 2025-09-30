package com.selammdm.mdm_back_end.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class FileAssetDto {

    private Long id;
    private String path;
    private String type;
    private String description;
}
