package com.selammdm.mdm_back_end.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FileSearchRequest {

    private String query;
    private int page = 0;
    private int size = 20;
}
