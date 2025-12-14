package com.example.demo.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.example.demo.repository.ApplicationRepository;
import com.example.demo.dto.Aplication.ApplicationRequestDto;
import com.example.demo.dto.Aplication.ApplicationResponseDto;
import com.example.demo.dto.mapper.ApplicationMapper;
import com.example.demo.entidad.Application;
import com.example.demo.exception.ResourceNotFoundException;
import com.example.demo.service.ApplicationService;

@Service
@RequiredArgsConstructor
public class ApplicationServiceImpl implements ApplicationService {

    private final ApplicationRepository applicationRepository;

    @Override
    public ApplicationResponseDto crearApplication(ApplicationRequestDto dto) {
        Application entity = ApplicationMapper.toEntity(dto);
        Application saved = applicationRepository.save(entity);
        return ApplicationMapper.toDto(saved);
    }

    @Override
    public List<ApplicationResponseDto> listarApplications() {
        return applicationRepository.findAll()
                .stream().map(ApplicationMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public ApplicationResponseDto actualizarApplication(Long id, ApplicationRequestDto dto) {
        Application application = applicationRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "❌ Application con ID " + id + " no encontrada"
                ));

        ApplicationMapper.updateEntityFromDto(dto, application);
        Application actualizado = applicationRepository.save(application);

        return ApplicationMapper.toDto(actualizado);
    }
}
