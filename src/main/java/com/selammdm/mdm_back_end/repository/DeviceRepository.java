package com.selammdm.mdm_back_end.repository;

import com.selammdm.mdm_back_end.model.entity.Device;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface DeviceRepository extends JpaRepository<Device, Long> {

    Optional<Device> findByNumber(String number);

    Page<Device> findByNameContainingIgnoreCaseOrNumberContainingIgnoreCase(String name, String number, Pageable pageable);

    List<Device> findTop10ByNameContainingIgnoreCase(String name);
}
