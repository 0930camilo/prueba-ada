package com.example.demo.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.example.demo.repository.CompanyRepository;
import com.example.demo.dto.Company.CompanyRequestDto;
import com.example.demo.dto.Company.CompanyResponseDto;
import com.example.demo.dto.mapper.CompanyMapper;
import com.example.demo.entidad.Company;
import com.example.demo.service.CompanyService;
import com.example.demo.exception.ResourceNotFoundException;

@Service
@RequiredArgsConstructor
public class CompanyServiceImpl implements CompanyService {

    private final CompanyRepository companyRepository;

    @Override
    public CompanyResponseDto crearCompany(CompanyRequestDto dto) {
        Company entity = CompanyMapper.toEntity(dto);
        Company saved = companyRepository.save(entity);
        return CompanyMapper.toDto(saved);
    }

    @Override
    public List<CompanyResponseDto> listarCompanies() {
        return companyRepository.findAll()
                .stream().map(CompanyMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public CompanyResponseDto actualizarCompany(Long id, CompanyRequestDto dto) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "❌ La Company con ID " + id + " no existe"
                ));

        CompanyMapper.updateEntityFromDto(dto, company);
        Company actualizado = companyRepository.save(company);
        return CompanyMapper.toDto(actualizado);
    }

    @Override
    public void eliminarCompany(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "❌ La Company con ID " + id + " no existe"
                ));
        companyRepository.delete(company);
    }

    @Override
    public CompanyResponseDto obtenerCompanyPorId(Long id) {
        Company company = companyRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                    "❌ La Company con ID " + id + " no existe"
                ));
        return CompanyMapper.toDto(company);
    }
}