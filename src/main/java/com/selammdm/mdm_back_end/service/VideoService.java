package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.VideoDto;
import com.selammdm.mdm_back_end.model.entity.Video;
import com.selammdm.mdm_back_end.repository.VideoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class VideoService {

    private final VideoRepository videoRepository;

    @Transactional(readOnly = true)
    public List<VideoDto> findAll() {
        return videoRepository.findAll().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
    }

    public VideoDto create(VideoDto dto) {
        Video video = new Video();
        copy(dto, video);
        return toDto(videoRepository.save(video));
    }

    public void delete(Long id) {
        videoRepository.deleteById(id);
    }

    private VideoDto toDto(Video video) {
        return VideoDto.builder()
                .id(video.getId())
                .fileName(video.getFileName())
                .title(video.getTitle())
                .description(video.getDescription())
                .build();
    }

    private void copy(VideoDto dto, Video video) {
        video.setFileName(dto.getFileName());
        video.setTitle(dto.getTitle());
        video.setDescription(dto.getDescription());
    }
}
