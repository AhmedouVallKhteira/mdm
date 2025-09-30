package com.selammdm.mdm_back_end.repository;

import com.selammdm.mdm_back_end.model.entity.Configuration;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ConfigurationRepository extends JpaRepository<Configuration, Long> {

    Optional<Configuration> findByNameIgnoreCase(String name);
}
