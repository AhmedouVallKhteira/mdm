package com.selammdm.mdm_back_end.controller;

import com.selammdm.mdm_back_end.model.dto.ApiResponse;
import com.selammdm.mdm_back_end.model.dto.DeviceGroupDto;
import com.selammdm.mdm_back_end.service.DeviceGroupService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest/private/groups")
@RequiredArgsConstructor
public class GroupController {

    private final DeviceGroupService deviceGroupService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<DeviceGroupDto>>> list() {
        return ResponseEntity.ok(ApiResponse.success(deviceGroupService.findAll()));
    }
}
