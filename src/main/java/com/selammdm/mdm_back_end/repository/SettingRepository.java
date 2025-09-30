package com.selammdm.mdm_back_end.repository;

import com.selammdm.mdm_back_end.model.entity.Setting;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SettingRepository extends JpaRepository<Setting, Long> {

    Optional<Setting> findByKey(String key);

    List<Setting> findByScope(String scope);
}
