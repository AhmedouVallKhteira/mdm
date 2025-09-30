package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.DeviceGroupDto;
import com.selammdm.mdm_back_end.repository.DeviceGroupRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class DeviceGroupService {

    private final DeviceGroupRepository deviceGroupRepository;

    @Transactional(readOnly = true)
    public List<DeviceGroupDto> findAll() {
        return deviceGroupRepository.findAll().stream()
                .map(group -> DeviceGroupDto.builder()
                        .id(group.getId())
                        .name(group.getName())
                        .description(group.getDescription())
                        .build())
                .collect(Collectors.toList());
    }
}
