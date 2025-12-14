package com.example.demo.dto.mapper;

import com.example.demo.dto.VersionCompany.VersionCompanyRequestDto;
import com.example.demo.dto.VersionCompany.VersionCompanyResponseDto;
import com.example.demo.entidad.Company;
import com.example.demo.entidad.Version;
import com.example.demo.entidad.Version_company;

public class VersionCompanyMapper {

    public static Version_company toEntity(VersionCompanyRequestDto dto, Company company, Version version) {
        Version_company entity = new Version_company();
        entity.setVersion_company_description(dto.getVersion_company_description());
        entity.setCompany(company);
        entity.setVersion(version);
        return entity;
    }

    public static VersionCompanyResponseDto toDto(Version_company entity) {
        return new VersionCompanyResponseDto(
                entity.getVersion_company_id(),
                entity.getVersion_company_description(),
                entity.getCompany().getId_company(),
                entity.getCompany().getName_company(),
                entity.getVersion().getVersion_id(),
                entity.getVersion().getVersion(),
                entity.getVersion().getVersion_description()
        );
    }
}
