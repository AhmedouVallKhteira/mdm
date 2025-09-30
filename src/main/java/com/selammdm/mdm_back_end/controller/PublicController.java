package com.selammdm.mdm_back_end.controller;

import com.selammdm.mdm_back_end.model.dto.ApiResponse;
import com.selammdm.mdm_back_end.model.dto.NameUpdateRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/rest/public")
public class PublicController {

    private String companyName = "Mobile Device Manager";
    private String companyLogo = "default.png";

    @GetMapping("/name")
    public ResponseEntity<ApiResponse<String>> getName() {
        return ResponseEntity.ok(ApiResponse.success(companyName));
    }

    @PostMapping("/name")
    public ResponseEntity<ApiResponse<String>> updateName(@RequestBody NameUpdateRequest request) {
        this.companyName = request.getValue();
        return ResponseEntity.ok(ApiResponse.success(companyName));
    }

    @GetMapping("/logo")
    public ResponseEntity<ApiResponse<String>> getLogo() {
        return ResponseEntity.ok(ApiResponse.success(companyLogo));
    }

    @PostMapping("/logo")
    public ResponseEntity<ApiResponse<String>> updateLogo(@RequestBody NameUpdateRequest request) {
        this.companyLogo = request.getValue();
        return ResponseEntity.ok(ApiResponse.success(companyLogo));
    }
}
