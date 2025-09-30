package com.selammdm.mdm_back_end.repository;

import com.selammdm.mdm_back_end.model.entity.Application;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

    Optional<Application> findByPackageId(String packageId);

    Page<Application> findByNameContainingIgnoreCaseOrPackageIdContainingIgnoreCase(String name, String pkg, Pageable pageable);
}
