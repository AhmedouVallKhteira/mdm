package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.SummaryDto;
import com.selammdm.mdm_back_end.repository.ApplicationRepository;
import com.selammdm.mdm_back_end.repository.CustomerRepository;
import com.selammdm.mdm_back_end.repository.DeviceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SummaryService {

    private final DeviceRepository deviceRepository;
    private final ApplicationRepository applicationRepository;
    private final CustomerRepository customerRepository;

    public SummaryDto getSummary() {
        return SummaryDto.builder()
                .devices(deviceRepository.count())
                .applications(applicationRepository.count())
                .customers(customerRepository.count())
                .build();
    }
}
