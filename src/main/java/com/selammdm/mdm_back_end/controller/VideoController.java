package com.selammdm.mdm_back_end.controller;

import com.selammdm.mdm_back_end.model.dto.ApiResponse;
import com.selammdm.mdm_back_end.model.dto.VideoDto;
import com.selammdm.mdm_back_end.service.VideoService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/rest/videos")
@RequiredArgsConstructor
public class VideoController {

    private final VideoService videoService;

    @GetMapping
    public ResponseEntity<ApiResponse<List<VideoDto>>> list() {
        return ResponseEntity.ok(ApiResponse.success(videoService.findAll()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<VideoDto>> create(@RequestBody VideoDto dto) {
        return ResponseEntity.ok(ApiResponse.success(videoService.create(dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        videoService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
