package com.selammdm.mdm_back_end.model.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class BulkActionRequest {

    private List<Long> ids;
}
