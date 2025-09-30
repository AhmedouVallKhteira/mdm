package com.selammdm.mdm_back_end.repository;

import com.selammdm.mdm_back_end.model.entity.DeviceGroup;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DeviceGroupRepository extends JpaRepository<DeviceGroup, Long> {

    Optional<DeviceGroup> findByNameIgnoreCase(String name);
}
