package com.selammdm.mdm_back_end.repository;

import com.selammdm.mdm_back_end.model.entity.Video;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface VideoRepository extends JpaRepository<Video, Long> {

    Optional<Video> findByFileName(String fileName);
}
