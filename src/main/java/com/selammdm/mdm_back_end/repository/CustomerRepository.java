package com.selammdm.mdm_back_end.repository;

import com.selammdm.mdm_back_end.model.entity.Customer;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customer, Long> {

    Optional<Customer> findByEmailIgnoreCase(String email);

    Page<Customer> findByNameContainingIgnoreCase(String name, Pageable pageable);
}
