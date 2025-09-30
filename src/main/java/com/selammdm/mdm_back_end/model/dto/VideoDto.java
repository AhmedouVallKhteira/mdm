package com.selammdm.mdm_back_end.model.dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class VideoDto {

    private Long id;
    private String fileName;
    private String title;
    private String description;
}
