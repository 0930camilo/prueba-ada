package com.example.demo.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.example.demo.repository.ApplicationRepository;
import com.example.demo.repository.VersionRepository;
import com.example.demo.dto.Version.VersionRequestDto;
import com.example.demo.dto.Version.VersionResponseDto;
import com.example.demo.dto.mapper.VersionMapper;
import com.example.demo.entidad.Application;
import com.example.demo.entidad.Version;
import com.example.demo.service.VersionService;
import com.example.demo.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class VersionServiceImpl implements VersionService {

    private final VersionRepository versionRepository;
    private final ApplicationRepository applicationRepository;

    @Override
    public VersionResponseDto crearVersion(VersionRequestDto dto) {

        Application app = applicationRepository.findById(dto.getApplication_id())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "❌ Application con ID " + dto.getApplication_id() + " no existe"
                ));

        Version entity = VersionMapper.toEntity(dto, app);
        Version saved = versionRepository.save(entity);

        return VersionMapper.toDto(saved);
    }


    @Override
    public List<VersionResponseDto> listarVersions() {
        return versionRepository.findAll()
                .stream().map(VersionMapper::toDto)
                .collect(Collectors.toList());
    }   

   @Override
public VersionResponseDto actualizarVersion(Long id, VersionRequestDto dto) {
    Version version = versionRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Versión no encontrada"));

    Application app = null;

    if (dto.getApplication_id() != null) {
        app = applicationRepository.findById(dto.getApplication_id())
                .orElseThrow(() -> new ResourceNotFoundException("Application no encontrada"));
    }

    VersionMapper.updateEntityFromDto(dto, version, app);

    Version updated = versionRepository.save(version);
    return VersionMapper.toDto(updated);
}

}
