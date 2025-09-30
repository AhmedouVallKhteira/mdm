package com.selammdm.mdm_back_end.service;

import com.selammdm.mdm_back_end.model.dto.FileAssetDto;
import com.selammdm.mdm_back_end.model.dto.FileSearchRequest;
import com.selammdm.mdm_back_end.model.dto.PagedResponse;
import com.selammdm.mdm_back_end.model.entity.FileAsset;
import com.selammdm.mdm_back_end.repository.FileAssetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Transactional
public class FileAssetService {

    private final FileAssetRepository fileAssetRepository;

    @Transactional(readOnly = true)
    public PagedResponse<FileAssetDto> search(FileSearchRequest request) {
        PageRequest pageRequest = PageRequest.of(Math.max(request.getPage(), 0), Math.max(request.getSize(), 1));
        String query = request.getQuery() == null ? "" : request.getQuery();
        Page<FileAsset> page = fileAssetRepository.findByPathContainingIgnoreCase(query, pageRequest);
        List<FileAssetDto> items = page.getContent().stream()
                .map(this::toDto)
                .collect(Collectors.toList());
        return PagedResponse.<FileAssetDto>builder()
                .items(items)
                .total(page.getTotalElements())
                .page(page.getNumber())
                .size(page.getSize())
                .build();
    }

    public FileAssetDto create(FileAssetDto dto) {
        FileAsset asset = new FileAsset();
        copy(dto, asset);
        return toDto(fileAssetRepository.save(asset));
    }

    public void delete(Long id) {
        fileAssetRepository.deleteById(id);
    }

    @Transactional(readOnly = true)
    public FileAssetDto getById(Long id) {
        return fileAssetRepository.findById(id)
                .map(this::toDto)
                .orElse(null);
    }

    private FileAssetDto toDto(FileAsset asset) {
        return FileAssetDto.builder()
                .id(asset.getId())
                .path(asset.getPath())
                .type(asset.getType())
                .description(asset.getDescription())
                .build();
    }

    private void copy(FileAssetDto dto, FileAsset asset) {
        asset.setPath(dto.getPath());
        asset.setType(dto.getType());
        asset.setDescription(dto.getDescription());
    }
}
