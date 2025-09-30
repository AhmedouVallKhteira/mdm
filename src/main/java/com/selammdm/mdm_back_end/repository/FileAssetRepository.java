package com.selammdm.mdm_back_end.repository;

import com.selammdm.mdm_back_end.model.entity.FileAsset;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface FileAssetRepository extends JpaRepository<FileAsset, Long> {

    Page<FileAsset> findByPathContainingIgnoreCase(String path, Pageable pageable);
}
