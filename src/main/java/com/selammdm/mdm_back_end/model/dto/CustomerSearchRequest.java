package com.selammdm.mdm_back_end.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CustomerSearchRequest {

    private String query;
    private boolean activeOnly = false;
    private int page = 0;
    private int size = 20;
}
