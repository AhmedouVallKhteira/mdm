package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.ApplicationDto;
import com.selammdm.mdm_back_end.model.dto.ApplicationSearchRequest;
import com.selammdm.mdm_back_end.model.dto.PagedResponse;
import com.selammdm.mdm_back_end.model.entity.Application;
import com.selammdm.mdm_back_end.model.entity.Customer;
import com.selammdm.mdm_back_end.repository.ApplicationRepository;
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
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final CustomerRepository customerRepository;

    @Transactional(readOnly = true)
    public PagedResponse<ApplicationDto> search(ApplicationSearchRequest request) {
        PageRequest pageRequest = PageRequest.of(Math.max(request.getPage(), 0), Math.max(request.getSize(), 1));
        String query = request.getQuery() == null ? "" : request.getQuery();
        Page<Application> page = applicationRepository
                .findByNameContainingIgnoreCaseOrPackageIdContainingIgnoreCase(query, query, pageRequest);
        List<ApplicationDto> items = page.getContent().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return PagedResponse.<ApplicationDto>builder()
                .items(items)
                .total(page.getTotalElements())
                .page(page.getNumber())
                .size(page.getSize())
                .build();
    }

    @Transactional(readOnly = true)
    public ApplicationDto getById(Long id) {
        return applicationRepository.findById(id).map(this::toDto).orElse(null);
    }

    public ApplicationDto create(ApplicationDto dto) {
        Application application = new Application();
        copy(dto, application);
        return toDto(applicationRepository.save(application));
    }

    public ApplicationDto update(Long id, ApplicationDto dto) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Application not found"));
        copy(dto, application);
        return toDto(applicationRepository.save(application));
    }

    public void delete(Long id) {
        applicationRepository.deleteById(id);
    }

    private ApplicationDto toDto(Application application) {
        return ApplicationDto.builder()
                .id(application.getId())
                .name(application.getName())
                .packageId(application.getPackageId())
                .version(application.getVersion())
                .customerId(application.getCustomer() != null ? application.getCustomer().getId() : null)
                .build();
    }

    private void copy(ApplicationDto dto, Application application) {
        application.setName(dto.getName());
        application.setPackageId(dto.getPackageId());
        application.setVersion(dto.getVersion());
        application.setCustomer(resolveCustomer(dto.getCustomerId()));
    }

    private Customer resolveCustomer(Long id) {
        if (id == null) {
            return null;
        }
        return customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }
}
