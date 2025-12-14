package com.example.demo.service;

import java.util.List;


import com.example.demo.dto.Company.CompanyRequestDto;
import com.example.demo.dto.Company.CompanyResponseDto;

public interface CompanyService {

    CompanyResponseDto crearCompany(CompanyRequestDto dto);
    List<CompanyResponseDto> listarCompanies();
    CompanyResponseDto actualizarCompany(Long id, CompanyRequestDto dto);
    void eliminarCompany(Long id);
    CompanyResponseDto obtenerCompanyPorId(Long id);

}
