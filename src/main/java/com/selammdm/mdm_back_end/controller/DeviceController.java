package com.selammdm.mdm_back_end.controller;

import com.selammdm.mdm_back_end.model.dto.ApiResponse;
import com.selammdm.mdm_back_end.model.dto.AssignGroupRequest;
import com.selammdm.mdm_back_end.model.dto.BulkActionRequest;
import com.selammdm.mdm_back_end.model.dto.DeviceDto;
import com.selammdm.mdm_back_end.model.dto.DeviceSearchRequest;
import com.selammdm.mdm_back_end.model.dto.PagedResponse;
import com.selammdm.mdm_back_end.service.DeviceService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest/private/devices")
@RequiredArgsConstructor
public class DeviceController {

    private final DeviceService deviceService;

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<PagedResponse<DeviceDto>>> search(@RequestBody DeviceSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(deviceService.searchDevices(request)));
    }

    @GetMapping("/number/{number}")
    public ResponseEntity<ApiResponse<DeviceDto>> getByNumber(@PathVariable String number) {
        return ResponseEntity.ok(ApiResponse.success(deviceService.getByNumber(number)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<DeviceDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(deviceService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<DeviceDto>> create(@RequestBody DeviceDto request) {
        return ResponseEntity.ok(ApiResponse.success(deviceService.create(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<DeviceDto>> update(@PathVariable Long id, @RequestBody DeviceDto request) {
        return ResponseEntity.ok(ApiResponse.success(deviceService.update(id, request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        deviceService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @PostMapping("/deleteBulk")
    public ResponseEntity<ApiResponse<Void>> deleteBulk(@RequestBody BulkActionRequest request) {
        deviceService.deleteBulk(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @PostMapping("/groupBulk")
    public ResponseEntity<ApiResponse<Void>> groupBulk(@RequestBody AssignGroupRequest request) {
        deviceService.assignGroup(request);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @GetMapping("/autocomplete")
    public ResponseEntity<ApiResponse<List<DeviceDto>>> autocomplete(@RequestParam(required = false) String value) {
        return ResponseEntity.ok(ApiResponse.success(deviceService.autocomplete(value)));
    }

    @PutMapping("/{id}/description")
    public ResponseEntity<ApiResponse<DeviceDto>> updateDescription(@PathVariable Long id, @RequestBody DeviceDto request) {
        DeviceDto device = deviceService.getById(id);
        if (device == null) {
            return ResponseEntity.ok(ApiResponse.failure("Device not found"));
        }
        device.setName(request.getName());
        return ResponseEntity.ok(ApiResponse.success(deviceService.update(id, device)));
    }
}
