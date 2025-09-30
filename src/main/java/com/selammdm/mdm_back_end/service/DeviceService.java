package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.AssignGroupRequest;
import com.selammdm.mdm_back_end.model.dto.BulkActionRequest;
import com.selammdm.mdm_back_end.model.dto.DeviceDto;
import com.selammdm.mdm_back_end.model.dto.DeviceSearchRequest;
import com.selammdm.mdm_back_end.model.dto.PagedResponse;
import com.selammdm.mdm_back_end.model.entity.Configuration;
import com.selammdm.mdm_back_end.model.entity.Customer;
import com.selammdm.mdm_back_end.model.entity.Device;
import com.selammdm.mdm_back_end.model.entity.DeviceGroup;
import com.selammdm.mdm_back_end.repository.ConfigurationRepository;
import com.selammdm.mdm_back_end.repository.CustomerRepository;
import com.selammdm.mdm_back_end.repository.DeviceGroupRepository;
import com.selammdm.mdm_back_end.repository.DeviceRepository;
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
public class DeviceService {

    private final DeviceRepository deviceRepository;
    private final DeviceGroupRepository deviceGroupRepository;
    private final ConfigurationRepository configurationRepository;
    private final CustomerRepository customerRepository;

    @Transactional(readOnly = true)
    public PagedResponse<DeviceDto> searchDevices(DeviceSearchRequest request) {
        PageRequest pageRequest = PageRequest.of(Math.max(request.getPage(), 0), Math.max(request.getSize(), 1));
        Page<Device> page = deviceRepository
                .findByNameContainingIgnoreCaseOrNumberContainingIgnoreCase(
                        request.getQuery() == null ? "" : request.getQuery(),
                        request.getQuery() == null ? "" : request.getQuery(),
                        pageRequest
                );
        List<DeviceDto> items = page.getContent().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return PagedResponse.<DeviceDto>builder()
                .items(items)
                .total(page.getTotalElements())
                .page(page.getNumber())
                .size(page.getSize())
                .build();
    }

    @Transactional(readOnly = true)
    public DeviceDto getById(Long id) {
        return deviceRepository.findById(id).map(this::toDto).orElse(null);
    }

    @Transactional(readOnly = true)
    public DeviceDto getByNumber(String number) {
        return deviceRepository.findByNumber(number).map(this::toDto).orElse(null);
    }

    public DeviceDto create(DeviceDto dto) {
        Device device = new Device();
        copy(dto, device);
        return toDto(deviceRepository.save(device));
    }

    public DeviceDto update(Long id, DeviceDto dto) {
        Device device = deviceRepository.findById(id).orElseThrow(() -> new IllegalArgumentException("Device not found"));
        copy(dto, device);
        return toDto(deviceRepository.save(device));
    }

    public void delete(Long id) {
        deviceRepository.deleteById(id);
    }

    public void deleteBulk(BulkActionRequest request) {
        if (request.getIds() != null) {
            deviceRepository.deleteAllById(request.getIds());
        }
    }

    public void assignGroup(AssignGroupRequest request) {
        if (request.getDeviceIds() == null || request.getGroupId() == null) {
            return;
        }
        DeviceGroup group = deviceGroupRepository.findById(request.getGroupId())
                .orElseThrow(() -> new IllegalArgumentException("Group not found"));
        List<Device> devices = deviceRepository.findAllById(request.getDeviceIds());
        devices.forEach(device -> device.setGroup(group));
        deviceRepository.saveAll(devices);
    }

    @Transactional(readOnly = true)
    public List<DeviceDto> autocomplete(String value) {
        String query = value == null ? "" : value;
        return deviceRepository.findTop10ByNameContainingIgnoreCase(query).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    private DeviceDto toDto(Device device) {
        return DeviceDto.builder()
                .id(device.getId())
                .name(device.getName())
                .number(device.getNumber())
                .status(device.getStatus())
                .configurationId(device.getConfiguration() != null ? device.getConfiguration().getId() : null)
                .groupId(device.getGroup() != null ? device.getGroup().getId() : null)
                .customerId(device.getCustomer() != null ? device.getCustomer().getId() : null)
                .build();
    }

    private void copy(DeviceDto dto, Device device) {
        device.setName(dto.getName());
        device.setNumber(dto.getNumber());
        device.setStatus(dto.getStatus() == null ? "UNKNOWN" : dto.getStatus());
        device.setConfiguration(resolveConfiguration(dto.getConfigurationId()));
        device.setGroup(resolveGroup(dto.getGroupId()));
        device.setCustomer(resolveCustomer(dto.getCustomerId()));
    }

    private Configuration resolveConfiguration(Long id) {
        if (id == null) {
            return null;
        }
        return configurationRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Configuration not found"));
    }

    private DeviceGroup resolveGroup(Long id) {
        if (id == null) {
            return null;
        }
        return deviceGroupRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Group not found"));
    }

    private Customer resolveCustomer(Long id) {
        if (id == null) {
            return null;
        }
        return customerRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Customer not found"));
    }
}
