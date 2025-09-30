package com.selammdm.mdm_back_end.controller;

import com.selammdm.mdm_back_end.model.dto.ApiResponse;
import com.selammdm.mdm_back_end.model.dto.SummaryDto;
import com.selammdm.mdm_back_end.service.SummaryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/public/stats")
@RequiredArgsConstructor
public class StatsController {

    private final SummaryService summaryService;

    @GetMapping
    public ResponseEntity<ApiResponse<SummaryDto>> stats() {
        return ResponseEntity.ok(ApiResponse.success(summaryService.getSummary()));
    }
}
