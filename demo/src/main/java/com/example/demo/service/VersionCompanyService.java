package com.example.demo.service;

import com.example.demo.dto.VersionCompany.VersionCompanyRequestDto;
import com.example.demo.dto.VersionCompany.VersionCompanyResponseDto;
import java.util.List;

public interface VersionCompanyService {

    VersionCompanyResponseDto crear(VersionCompanyRequestDto dto);

    List<VersionCompanyResponseDto> listar();

    VersionCompanyResponseDto actualizar(Long id, VersionCompanyRequestDto dto);
}
