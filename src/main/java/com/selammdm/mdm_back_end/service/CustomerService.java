package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.CustomerDto;
import com.selammdm.mdm_back_end.model.dto.CustomerSearchRequest;
import com.selammdm.mdm_back_end.model.dto.PagedResponse;
import com.selammdm.mdm_back_end.model.entity.Customer;
import com.selammdm.mdm_back_end.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;

    @Transactional(readOnly = true)
    public PagedResponse<CustomerDto> search(CustomerSearchRequest request) {
        PageRequest pageRequest = PageRequest.of(Math.max(request.getPage(), 0), Math.max(request.getSize(), 1));
        String query = request.getQuery() == null ? "" : request.getQuery();
        Page<Customer> page = customerRepository.findByNameContainingIgnoreCase(query, pageRequest);
        List<CustomerDto> items = page.getContent().stream()
                .filter(customer -> !request.isActiveOnly() || customer.isActive())
                .map(this::toDto)
                .collect(Collectors.toList());
        return PagedResponse.<CustomerDto>builder()
                .items(items)
                .total(page.getTotalElements())
                .page(page.getNumber())
                .size(page.getSize())
                .build();
    }

    @Transactional(readOnly = true)
    public CustomerDto getById(Long id) {
        return customerRepository.findById(id).map(this::toDto).orElse(null);
    }

    public CustomerDto create(CustomerDto dto) {
        Customer customer = new Customer();
        copy(dto, customer);
        return toDto(customerRepository.save(customer));
    }

    public CustomerDto update(Long id, CustomerDto dto) {
        Customer customer = customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
        copy(dto, customer);
        return toDto(customerRepository.save(customer));
    }

    public void delete(Long id) {
        customerRepository.deleteById(id);
    }

    private CustomerDto toDto(Customer customer) {
        return CustomerDto.builder()
                .id(customer.getId())
                .name(customer.getName())
                .email(customer.getEmail())
                .active(customer.isActive())
                .build();
    }

    private void copy(CustomerDto dto, Customer customer) {
        customer.setName(dto.getName());
        customer.setEmail(dto.getEmail());
        customer.setActive(dto.isActive());
    }
}
