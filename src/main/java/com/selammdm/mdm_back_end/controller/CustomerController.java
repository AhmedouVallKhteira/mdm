package com.selammdm.mdm_back_end.controller;

import com.selammdm.mdm_back_end.model.dto.ApiResponse;
import com.selammdm.mdm_back_end.model.dto.CustomerDto;
import com.selammdm.mdm_back_end.model.dto.CustomerSearchRequest;
import com.selammdm.mdm_back_end.model.dto.PagedResponse;
import com.selammdm.mdm_back_end.service.CustomerService;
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
@RequestMapping("/rest/private/customers")
@RequiredArgsConstructor
public class CustomerController {

    private final CustomerService customerService;

    @PostMapping("/search")
    public ResponseEntity<ApiResponse<PagedResponse<CustomerDto>>> search(@RequestBody CustomerSearchRequest request) {
        return ResponseEntity.ok(ApiResponse.success(customerService.search(request)));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerDto>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.success(customerService.getById(id)));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CustomerDto>> create(@RequestBody CustomerDto dto) {
        return ResponseEntity.ok(ApiResponse.success(customerService.create(dto)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CustomerDto>> update(@PathVariable Long id, @RequestBody CustomerDto dto) {
        return ResponseEntity.ok(ApiResponse.success(customerService.update(id, dto)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        customerService.delete(id);
        return ResponseEntity.ok(ApiResponse.success(null));
    }
}
