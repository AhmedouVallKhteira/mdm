package com.selammdm.mdm_back_end.controller;

import com.selammdm.mdm_back_end.model.dto.ApiResponse;
import com.selammdm.mdm_back_end.model.dto.FileAssetDto;
import com.selammdm.mdm_back_end.model.dto.FileSearchRequest;
import com.selammdm.mdm_back_end.model.dto.PagedResponse;
import com.selammdm.mdm_back_end.service.FileAssetService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/private/web-ui-files")
@RequiredArgsConstructor
public class FileAssetController {

    private final FileAssetService fileAssetService;

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<PagedResponse<FileAssetDto>>> search(@RequestBody FileSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(fileAssetService.search(request)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<FileAssetDto>> create(@RequestBody FileAssetDto request) {
        return ResponseEntity.ok(ApiResponse.success(fileAssetService.create(request)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        fileAssetService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<FileAssetDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(fileAssetService.getById(id)));
    }
}
