package com.selammdm.mdm_back_end.model.dto;

import lombok.Builder;
import lombok.Getter;

import java.util.List;

@Getter
@Builder
public class PagedResponse<T> {

    private final List<T> items;
    private final long total;
    private final int page;
    private final int size;
}
