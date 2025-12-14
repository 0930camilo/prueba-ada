package com.example.demo.service.impl;

import java.util.List;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.example.demo.repository.CompanyRepository;
import com.example.demo.repository.VersionRepository;
import com.example.demo.repository.VersionCompanyRepository;
import com.example.demo.dto.VersionCompany.VersionCompanyRequestDto;
import com.example.demo.dto.VersionCompany.VersionCompanyResponseDto;
import com.example.demo.dto.mapper.VersionCompanyMapper;
import com.example.demo.entidad.Company;
import com.example.demo.entidad.Version;
import com.example.demo.entidad.Version_company;
import com.example.demo.service.VersionCompanyService;
import com.example.demo.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class VersionCompanyServiceImpl implements VersionCompanyService {

    private final VersionCompanyRepository versionCompanyRepository;
    private final CompanyRepository companyRepository;
    private final VersionRepository versionRepository;

    @Override
    public VersionCompanyResponseDto crear(VersionCompanyRequestDto dto) {

        Company company = companyRepository.findById(dto.getCompany_id())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "❌ La Company con ID " + dto.getCompany_id() + " no existe"
                ));

        Version version = versionRepository.findById(dto.getVersion_id())
                .orElseThrow(() -> new ResourceNotFoundException(
                        "❌ La Versión con ID " + dto.getVersion_id() + " no existe"
                ));

        Version_company entity = VersionCompanyMapper.toEntity(dto, company, version);

        return VersionCompanyMapper.toDto(versionCompanyRepository.save(entity));
    }

    @Override
    public List<VersionCompanyResponseDto> listar() {
        return versionCompanyRepository.findAll()
                .stream()
                .map(VersionCompanyMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public VersionCompanyResponseDto actualizar(Long id, VersionCompanyRequestDto dto) {

        Version_company entity = versionCompanyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "❌ La relación Version-Company con ID " + id + " no existe"
                ));

        if (dto.getVersion_company_description() != null) {
            entity.setVersion_company_description(dto.getVersion_company_description());
        }

        if (dto.getCompany_id() != null) {
            Company company = companyRepository.findById(dto.getCompany_id())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "❌ La Company con ID " + dto.getCompany_id() + " no existe"
                    ));
            entity.setCompany(company);
        }

        if (dto.getVersion_id() != null) {
            Version version = versionRepository.findById(dto.getVersion_id())
                    .orElseThrow(() -> new ResourceNotFoundException(
                            "❌ La Versión con ID " + dto.getVersion_id() + " no existe"
                    ));
            entity.setVersion(version);
        }

        return VersionCompanyMapper.toDto(versionCompanyRepository.save(entity));
    }
}
