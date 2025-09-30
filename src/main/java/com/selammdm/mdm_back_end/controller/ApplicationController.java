package com.selammdm.mdm_back_end.controller;

import com.selammdm.mdm_back_end.model.dto.ApiResponse;
import com.selammdm.mdm_back_end.model.dto.ApplicationDto;
import com.selammdm.mdm_back_end.model.dto.ApplicationSearchRequest;
import com.selammdm.mdm_back_end.model.dto.PagedResponse;
import com.selammdm.mdm_back_end.service.ApplicationService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/private/applications")
@RequiredArgsConstructor
public class ApplicationController {

    private final ApplicationService applicationService;

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<PagedResponse<ApplicationDto>>> search(@RequestBody ApplicationSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(applicationService.search(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(applicationService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<ApplicationDto>> create(@RequestBody ApplicationDto dto) {
        return ResponseEntity.ok(ApiResponse.success(applicationService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<ApplicationDto>> update(@PathVariable Long id, @RequestBody ApplicationDto dto) {
        return ResponseEntity.ok(ApiResponse.success(applicationService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        applicationService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
