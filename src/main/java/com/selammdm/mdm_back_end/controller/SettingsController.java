package com.selammdm.mdm_back_end.controller;

import com.selammdm.mdm_back_end.model.dto.ApiResponse;
import com.selammdm.mdm_back_end.model.dto.SettingDto;
import com.selammdm.mdm_back_end.model.dto.SettingUpdateRequest;
import com.selammdm.mdm_back_end.service.SettingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest/private/settings")
@RequiredArgsConstructor
public class SettingsController {

    private final SettingService settingService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<SettingDto>>> getByScope(@RequestParam String scope) {
        return ResponseEntity.ok(ApiResponse.success(settingService.getByScope(scope)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<SettingDto>> save(@RequestBody SettingUpdateRequest request) {
        return ResponseEntity.ok(ApiResponse.success(settingService.save(request)));
    }
}
