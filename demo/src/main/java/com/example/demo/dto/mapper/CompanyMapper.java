package com.example.demo.dto.mapper;

import com.example.demo.dto.Company.CompanyRequestDto;
import com.example.demo.dto.Company.CompanyResponseDto;
import com.example.demo.entidad.Company;

public class CompanyMapper {

    // Convertir de DTO → Entidad (CREAR)
    public static Company toEntity(CompanyRequestDto dto) {
        Company c = new Company();
        c.setCodigo_company(dto.getCodigo_company());
        c.setName_company(dto.getName_company());
        c.setDescription_company(dto.getDescription_company());
        return c;
    }

    // Convertir de Entidad → DTO
    public static CompanyResponseDto toDto(Company c) {
        if (c == null) return null;
        return new CompanyResponseDto(
                c.getId_company(),
                c.getCodigo_company(),
                c.getName_company(),
                c.getDescription_company()
        );
    }

    // Actualizar entidad si los campos vienen en el DTO
    public static void updateEntityFromDto(CompanyRequestDto dto, Company entity) {
        if (dto.getCodigo_company() != null) {
            entity.setCodigo_company(dto.getCodigo_company());
        }
        if (dto.getName_company() != null) {
            entity.setName_company(dto.getName_company());
        }
        if (dto.getDescription_company() != null) {
            entity.setDescription_company(dto.getDescription_company());
        }
    }
}
