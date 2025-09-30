package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.SettingDto;
import com.selammdm.mdm_back_end.model.dto.SettingUpdateRequest;
import com.selammdm.mdm_back_end.model.entity.Setting;
import com.selammdm.mdm_back_end.repository.SettingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class SettingService {

    private final SettingRepository settingRepository;

    @Transactional(readOnly = true)
    public List<SettingDto> getByScope(String scope) {
        return settingRepository.findByScope(scope).stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public SettingDto save(SettingUpdateRequest request) {
        Setting setting = settingRepository.findByKey(request.getKey()).orElse(new Setting());
        setting.setKey(request.getKey());
        setting.setValue(request.getValue());
        setting.setScope(request.getScope());
        return toDto(settingRepository.save(setting));
    }

    private SettingDto toDto(Setting setting) {
        return SettingDto.builder()
                .id(setting.getId())
                .key(setting.getKey())
                .value(setting.getValue())
                .scope(setting.getScope())
                .build();
    }
}
