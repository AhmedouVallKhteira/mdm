package com.selammdm.mdm_back_end.repository;

import com.selammdm.mdm_back_end.model.entity.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRoleRepository extends JpaRepository<UserRole, Long> {

    Optional<UserRole> findByNameIgnoreCase(String name);
}
