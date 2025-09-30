package com.selammdm.mdm_back_end.model.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SummaryDto {

    private final long devices;
    private final long applications;
    private final long customers;
}
